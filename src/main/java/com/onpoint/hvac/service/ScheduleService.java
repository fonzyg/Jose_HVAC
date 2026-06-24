package com.onpoint.hvac.service;

import com.onpoint.hvac.model.ScheduleRequest;
import com.onpoint.hvac.notification.TextNotificationService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.LocalDate;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@Service
public class ScheduleService {

    private static final Logger log = LoggerFactory.getLogger(ScheduleService.class);

    private final AtomicLong idSequence = new AtomicLong(1000);
    private final CopyOnWriteArrayList<SavedScheduleRequest> requests = new CopyOnWriteArrayList<>();
    private final TextNotificationService textNotificationService;

    public ScheduleService(TextNotificationService textNotificationService) {
        this.textNotificationService = textNotificationService;
    }

    public SavedScheduleRequest save(ScheduleRequest request) {
        var saved = new SavedScheduleRequest(
                idSequence.incrementAndGet(),
                Instant.now(),
                request.getFullName().trim(),
                request.getPhoneNumber().trim(),
                trimToNull(request.getEmail()),
                request.getServiceNeeded().trim(),
                request.getPreferredDate(),
                trimToNull(request.getMessage())
        );

        requests.add(0, saved);
        log.info("New On Point HVAC schedule request received: {}", saved);
        textNotificationService.sendNewJobNotification(saved);
        return saved;
    }

    public Optional<SavedScheduleRequest> findById(long id) {
        return requests.stream()
                .filter(request -> request.id() == id)
                .findFirst();
    }

    public List<SavedScheduleRequest> recentRequests() {
        return requests.stream()
                .limit(10)
                .toList();
    }

    public List<CalendarDay> calendarDays() {
        var groupedRequests = requests.stream()
                .filter(request -> request.preferredDate() != null)
                .sorted(Comparator.comparing(SavedScheduleRequest::preferredDate))
                .collect(Collectors.groupingBy(
                        SavedScheduleRequest::preferredDate,
                        LinkedHashMap::new,
                        Collectors.toList()
                ));

        return groupedRequests.entrySet().stream()
                .map(entry -> new CalendarDay(entry.getKey(), entry.getValue()))
                .toList();
    }

    public List<SavedScheduleRequest> unscheduledRequests() {
        return requests.stream()
                .filter(request -> request.preferredDate() == null)
                .toList();
    }

    private String trimToNull(String value) {
        if (value == null || value.isBlank()) {
            return null;
        }
        return value.trim();
    }

    public record SavedScheduleRequest(
            long id,
            Instant submittedAt,
            String fullName,
            String phoneNumber,
            String email,
            String serviceNeeded,
            java.time.LocalDate preferredDate,
            String message
    ) {
    }

    public record CalendarDay(LocalDate date, List<SavedScheduleRequest> requests) {
    }
}
