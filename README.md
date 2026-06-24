# On Point HVAC

A professional Spring Boot Java web application for an HVAC company called **On Point HVAC**.

## Features

- Modern responsive service website
- Home, About, Services, Promotions, Schedule Call, and Seasonal Specials sections
- Thymeleaf templates rendered through Spring MVC
- `ScheduleRequest` model with validation
- Controller/service structure
- Form submission stored in memory and logged to the console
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
└── service/ScheduleService.java
```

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
