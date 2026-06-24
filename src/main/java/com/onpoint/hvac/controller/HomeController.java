package com.onpoint.hvac.controller;

import com.onpoint.hvac.model.ScheduleRequest;
import com.onpoint.hvac.notification.TextNotificationService;
import com.onpoint.hvac.service.ScheduleService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Controller
public class HomeController {

    private final ScheduleService scheduleService;
    private final TextNotificationService textNotificationService;

    public HomeController(ScheduleService scheduleService, TextNotificationService textNotificationService) {
        this.scheduleService = scheduleService;
        this.textNotificationService = textNotificationService;
    }

    @GetMapping("/")
    public String home(Model model) {
        if (!model.containsAttribute("scheduleRequest")) {
            model.addAttribute("scheduleRequest", new ScheduleRequest());
        }
        addPageData(model);
        return "index";
    }

    @PostMapping("/schedule")
    public String scheduleCall(
            @Valid @ModelAttribute("scheduleRequest") ScheduleRequest scheduleRequest,
            BindingResult bindingResult,
            Model model
    ) {
        if (bindingResult.hasErrors()) {
            addPageData(model);
            model.addAttribute("formError", "Please review the form and try again.");
            return "index";
        }

        var savedRequest = scheduleService.save(scheduleRequest);
        return "redirect:/schedule/success/" + savedRequest.id();
    }

    @GetMapping("/schedule/success/{id}")
    public String scheduleSuccess(@PathVariable long id, Model model) {
        var savedRequest = scheduleService.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Schedule request not found"));
        model.addAttribute("request", savedRequest);
        return "success";
    }

    @GetMapping("/admin/calendar")
    public String adminCalendar(Model model) {
        var calendarDays = scheduleService.calendarDays();
        var unscheduledRequests = scheduleService.unscheduledRequests();
        var recentRequests = scheduleService.recentRequests();

        model.addAttribute("calendarDays", calendarDays);
        model.addAttribute("unscheduledRequests", unscheduledRequests);
        model.addAttribute("recentRequests", recentRequests);
        model.addAttribute("recentTextNotifications", textNotificationService.recentNotifications());
        model.addAttribute("totalRequests", recentRequests.size());
        model.addAttribute("scheduledRequestCount", calendarDays.stream()
                .mapToInt(day -> day.requests().size())
                .sum());
        model.addAttribute("unscheduledRequestCount", unscheduledRequests.size());
        return "admin-calendar";
    }

    private void addPageData(Model model) {
        model.addAttribute("serviceOptions", serviceOptions());
        model.addAttribute("services", List.of(
                new SiteCard("HVAC Diagnostic & Repair", "Pinpoint system issues and get clear repair options before work begins."),
                new SiteCard("System Changeouts", "Replace aging equipment with efficient heating and cooling systems sized for the home."),
                new SiteCard("Remodel HVAC Work", "Ductwork, vents, returns, and system planning for remodels and additions."),
                new SiteCard("Heating Services", "Furnace service, safety checks, ignition repair, and winter comfort support."),
                new SiteCard("Cooling Services", "AC service, refrigerant checks, airflow fixes, and summer performance tune-ups."),
                new SiteCard("Home Warranty Work", "Support for homeowners using warranty coverage for eligible HVAC service.")
        ));
        model.addAttribute("promotions", List.of(
                "Free estimates",
                "We can beat many written competitor estimates",
                "Financing available",
                "Cash-pay discounts",
                "We work with home warranties"
        ));
        model.addAttribute("platformNotes", List.of(
                "Admin calendar booking is built into this website for owner review.",
                "New job requests trigger a text notification with the service and description.",
                "ServiceTitan can be added later as a paid CRM/dispatch integration.",
                "API credentials should stay on the backend, never in the browser."
        ));
        model.addAttribute("specials", List.of(
                new SiteCard("Diagnostic visit", "Call for pricing"),
                new SiteCard("Seasonal tune-up", "Starting at $89"),
                new SiteCard("Changeout estimate", "Free estimate"),
                new SiteCard("Emergency service", "Call for pricing")
        ));
    }

    private List<String> serviceOptions() {
        return List.of(
                "HVAC Diagnostic & Repair",
                "System Changeouts",
                "Remodel HVAC Work",
                "Heating Services",
                "Cooling Services",
                "Home Warranty Work"
        );
    }

    public record SiteCard(String title, String description) {
    }
}
