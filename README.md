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
- No ServiceTitan subscription required for the starter site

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

## No ServiceTitan Starter Plan

This project does not require a paid CRM subscription to run. The website stores booking requests in memory and shows them on an admin calendar for now. That keeps the starter plan cheap while still giving the business a working website, lead form, admin calendar, and text-notification logic.

## GitHub Setup

```bash
git init
git add .
git commit -m "Create On Point HVAC Spring Boot website"
git branch -M main
gh repo create on-point-hvac --public --source=. --remote=origin --push
```

If `gh` is not installed, create a new empty GitHub repository in the browser, then run:

```bash
git remote add origin https://github.com/YOUR-USERNAME/on-point-hvac.git
git branch -M main
git push -u origin main
```

## Go Live on DigitalOcean

Recommended cheapest/simple path: use **DigitalOcean App Platform** with this repo on GitHub.

Expected hosting cost:

- Cheapest App Platform web service: about `$5/month`
- Smoother starter size if memory is tight: about `$10/month`
- Domain name: about `$10-$25/year`
- Business email and real SMS are separate services

Steps:

1. Push this project to GitHub.
2. Log in to DigitalOcean.
3. Click **Create** -> **App Platform**.
4. Choose GitHub as the source and select the `on-point-hvac` repository.
5. Select the `main` branch.
6. Keep the source directory as `/`.
7. DigitalOcean will use the `Dockerfile` in this repo to build the Spring Boot app.
8. Set the resource type to **Web Service**.
9. Set the public HTTP port to `8080`.
10. Choose the smallest container first, usually `apps-s-1vcpu-0.5gb` at about `$5/month`.
11. If the app restarts or runs out of memory, upgrade to the `1 GB` size at about `$10/month`.
12. Add environment variables only if needed. For real SMS later, store API keys as encrypted environment variables.
13. Click **Create App**.
14. Wait for the build and deploy to finish.
15. Open the temporary `ondigitalocean.app` URL and test:
    - Home page
    - Schedule form
    - Success page
    - `/admin/calendar`
16. Add a custom domain from the app's **Networking** tab.
17. Either let DigitalOcean manage DNS with these nameservers:

```text
ns1.digitalocean.com
ns2.digitalocean.com
ns3.digitalocean.com
```

Or keep DNS at the current registrar and point a CNAME/A record to DigitalOcean as shown in the App Platform domain screen.

18. After DNS finishes updating, test the live domain on phone and desktop.

Production note: the current schedule requests are in memory, so they reset when the app restarts. Before using this for real business leads, add a database such as PostgreSQL.
