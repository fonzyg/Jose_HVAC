package com.onpoint.hvac;

import com.onpoint.hvac.notification.TextNotificationService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.containsString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrlPattern;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class HomeControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private TextNotificationService textNotificationService;

    @Test
    void rendersHomePage() throws Exception {
        mockMvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("On Point HVAC")))
                .andExpect(content().string(containsString("Reliable HVAC service backed by 25 years of experience.")));
    }

    @Test
    void acceptsScheduleRequest() throws Exception {
        mockMvc.perform(post("/schedule")
                        .param("fullName", "Alex Morgan")
                        .param("phoneNumber", "801-555-0100")
                        .param("email", "alex@example.com")
                        .param("serviceNeeded", "Cooling Services")
                        .param("preferredDate", "2099-07-15")
                        .param("message", "AC is not keeping up in the afternoon."))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrlPattern("/schedule/success/*"));

        assertThat(textNotificationService.recentNotifications())
                .anySatisfy(notification -> {
                    assertThat(notification.message()).contains("Cooling Services");
                    assertThat(notification.message()).contains("AC is not keeping up in the afternoon.");
                    assertThat(notification.providerStatus()).isEqualTo("LOGGED_ONLY");
                });
    }

    @Test
    void rendersAdminCalendar() throws Exception {
        mockMvc.perform(post("/schedule")
                        .param("fullName", "Sam Taylor")
                        .param("phoneNumber", "801-555-0177")
                        .param("email", "sam@example.com")
                        .param("serviceNeeded", "HVAC Diagnostic & Repair")
                        .param("preferredDate", "2099-08-20")
                        .param("message", "System makes a loud noise when cooling starts."))
                .andExpect(status().is3xxRedirection());

        mockMvc.perform(get("/admin/calendar"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Admin calendar")))
                .andExpect(content().string(containsString("Sam Taylor")))
                .andExpect(content().string(containsString("HVAC Diagnostic &amp; Repair")))
                .andExpect(content().string(containsString("Text notification log")));
    }
}
