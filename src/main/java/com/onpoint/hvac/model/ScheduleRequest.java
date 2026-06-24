package com.onpoint.hvac.model;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

public class ScheduleRequest {

    @NotBlank(message = "Full name is required")
    @Size(max = 80, message = "Full name must be 80 characters or fewer")
    private String fullName;

    @NotBlank(message = "Phone number is required")
    @Size(max = 24, message = "Phone number must be 24 characters or fewer")
    private String phoneNumber;

    @Email(message = "Enter a valid email address")
    @Size(max = 120, message = "Email must be 120 characters or fewer")
    private String email;

    @NotBlank(message = "Please select a service")
    private String serviceNeeded;

    @FutureOrPresent(message = "Preferred date cannot be in the past")
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate preferredDate;

    @Size(max = 700, message = "Message must be 700 characters or fewer")
    private String message;

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getServiceNeeded() {
        return serviceNeeded;
    }

    public void setServiceNeeded(String serviceNeeded) {
        this.serviceNeeded = serviceNeeded;
    }

    public LocalDate getPreferredDate() {
        return preferredDate;
    }

    public void setPreferredDate(LocalDate preferredDate) {
        this.preferredDate = preferredDate;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    @Override
    public String toString() {
        return "ScheduleRequest{" +
                "fullName='" + fullName + '\'' +
                ", phoneNumber='" + phoneNumber + '\'' +
                ", email='" + email + '\'' +
                ", serviceNeeded='" + serviceNeeded + '\'' +
                ", preferredDate=" + preferredDate +
                ", message='" + message + '\'' +
                '}';
    }
}
