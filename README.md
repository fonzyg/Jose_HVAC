# On Point HVAC

A professional Spring Boot Java web application for an HVAC company called **On Point HVAC**.

## Features

- Modern responsive service website
- Home, About, Services, Promotions, Schedule Call, and Seasonal Specials sections
- Thymeleaf templates rendered through Spring MVC
- `ScheduleRequest` model with validation
- Controller/service structure
- Form submission stored in memory and logged to the console
- Text notification service for new job requests and descriptions
- Success page after scheduling request submission
- Admin calendar at `/admin/calendar` for reviewing booking requests by preferred date
- ServiceTitan integration positioned as an optional paid CRM/dispatch upgrade

## Tech Stack

- Java 17
- Spring Boot 3
- Spring MVC
- Thymeleaf
- Maven
- Custom responsive CSS

## Run The Project

```bash
mvn spring-boot:run
```

Open the site:

```text
http://localhost:8080
```

Open the admin calendar:

```text
http://localhost:8080/admin/calendar
```

Run tests:

```bash
mvn test
```

## Project Structure

```text
src/main/java/com/onpoint/hvac
├── OnPointHvacApplication.java
├── controller/HomeController.java
├── model/ScheduleRequest.java
├── notification/TextNotificationService.java
└── service/ScheduleService.java
```

## Text Notifications

Every schedule form submission creates a text notification message for the admin phone number configured in `application.yml`.

For development, `ConsoleSmsGateway` logs the SMS content instead of sending a real text:

```text
New On Point HVAC job #1001: Cooling Services for Alex Morgan. Phone: 801-555-0100. Preferred date: 2099-07-15. Description: AC is not keeping up in the afternoon.
```

To send real text messages, replace `ConsoleSmsGateway` with a provider-backed implementation such as Twilio, MessageBird, or another SMS API. Keep API keys in environment variables or local config files that are not committed to Git.

## ServiceTitan Integration Note

ServiceTitan is a paid trade-business platform. This project does not require a ServiceTitan subscription to run. The website stores booking requests in memory and shows them on an admin calendar for now.

For a real ServiceTitan integration, the HVAC business would need an active ServiceTitan account and approved API/integration access. The backend would then send validated schedule requests to ServiceTitan as leads, bookings, customers, locations, or jobs depending on the company's workflow.

## GitHub Setup

```bash
git init
git add .
git commit -m "Create On Point HVAC Spring Boot website"
git branch -M main
gh repo create on-point-hvac --public --source=. --remote=origin --push
```
