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

## GitHub Setup

```bash
git init
git add .
git commit -m "Create On Point HVAC Spring Boot website"
git branch -M main
gh repo create on-point-hvac --public --source=. --remote=origin --push
```
