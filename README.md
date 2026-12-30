# Selenium Practice Web App

A small React application with a Java Selenium/TestNG automation framework and a GitHub Actions pipeline that validates the UI and publishes a production Docker image.

This project is designed as a portfolio sample for SDET, QA automation, and test automation engineer roles. The application is intentionally compact, but it includes realistic automation concerns: authenticated user flows, role-based navigation, form controls, browser alerts, dropdowns, reusable Page Objects, headless browser execution, failure screenshots, CI test execution, and Docker image publishing.

## Application Overview

The application under `react-app/` is a React 18 single-page app named `selenium-practice`.

It provides:

- A login screen with two valid users:
  - `admin` / `admin123`
  - `tester` / `test123`
- A form page with:
  - Browser alert toggle
  - Priority radio buttons
  - Interest checkboxes
  - Country dropdown
  - Submission success message
- A table page with paginated sample user data and in-memory user editing and deletion
- A search page with term, category, and status filters
- A progress page with a 25-second progress bar that can be restarted
- A frames page with text in the main document and two embedded iframes
- An admin page that is available only to the `admin` user
- Stable `data-testid` selectors for automation-friendly UI targeting

The app gives the Selenium framework several UI patterns to exercise without needing a backend service. Login credentials and data are hard-coded in the client for practice; this app does not provide real authentication or persistence.

## Repository Structure

```text
.
|-- .github/workflows/selenium.yml   # CI/CD workflow
|-- react-app/                       # React application and Dockerfile
|   |-- Dockerfile
|   |-- package.json
|   `-- src/
`-- selenium-tests/                  # Java Selenium TestNG framework
    |-- pom.xml
    |-- testng.xml
    |-- smoke-testng.xml
    |-- resources/screenshots/
    `-- src/
        |-- main/java/com/example/
        |   |-- base/
        |   |-- pages/
        |   `-- utils/
        `-- test/java/com/example/tests/
            |-- form/
            |-- accessibility/
            |-- frames/
            |-- login/
            |-- navigation/
            |-- progress/
            |-- screenshot/
            |-- search/
            |-- smoke/
            `-- table/
```

## Prerequisites

- Node.js 24, matching the GitHub Actions workflow
- npm
- Java 21 for CI parity, although the Maven compiler target is Java 17
- Maven
- Google Chrome (Selenium Manager resolves the matching ChromeDriver)
- Docker, if building or running the container image locally

## Run the Application Locally

From the React app directory:

```powershell
cd react-app
npm ci
npm start
```

The app runs at:

```text
http://localhost:3000
```

## Run the Selenium Tests Locally

Start the React app first, then run the TestNG suite from a second terminal:

```powershell
cd selenium-tests
mvn clean test
```

By default, the tests target:

```text
http://localhost:3000
```

To run against a different deployed environment:

```powershell
cd selenium-tests
mvn clean test -DbaseUrl=https://your-environment.example.com
```

The full suite uses Chrome by default. Select Firefox or enable headless mode with system properties:

```powershell
cd selenium-tests
mvn clean test -Dbrowser=firefox -Dheadless=true
```

To run the smaller browser smoke suite from `smoke-testng.xml` instead of the full suite:

```powershell
cd selenium-tests
mvn -Pbrowser-smoke clean test -Dbrowser=chrome -Dheadless=true
mvn -Pbrowser-smoke clean test -Dbrowser=firefox -Dheadless=true
```

## Test Framework

The automation framework is located in `selenium-tests/` and uses:

- Java
- Selenium WebDriver `4.54.0`
- TestNG `7.10.2`
- Maven Surefire `3.2.5`
- Chrome and Firefox WebDriver through Selenium Manager
- Headless or headed browser execution, controlled with the `headless` system property
- TestNG class-level parallel execution with four worker threads

### Framework Design

The suite follows the Page Object Model:

- `BasePage` wraps common WebDriver interactions such as find, click, set, scroll, and explicit waits.
- `BaseTest` owns browser lifecycle, application loading, shared page setup, and failure screenshot handling.
- Page classes in `src/main/java/com/example/pages/` model the app screens:
  - `LoginPage`
  - `FormPage`
  - `TablePage`
  - `AdminPage`
  - `SearchPage`
  - `ProgressPage`
  - `FramesPage`, which reads text from the main document and each iframe
- Utility classes in `src/main/java/com/example/utils/` provide reusable wait, dropdown, alert/switching, and driver helper methods.
- Test classes in `src/test/java/com/example/tests/` are grouped by feature area.

### Test Coverage

The TestNG suite covers:

- Keyboard tab order and Enter activation for the login flow, plus visible programmatic labels for username and password fields
- Valid admin login
- Valid tester login
- Invalid login error handling
- Role-based admin navigation
- Navigation between form, table, search, progress, frames, admin, and login pages
- Form submission success messaging
- Complete form submission journey: configure priority, interests, country, and alert behavior, then submit and verify the result and retained selections
- Browser alert text and acceptance
- Checkbox selection behavior
- Radio button selection behavior
- Country dropdown selection
- Search behavior
- Table pagination, user editing, and deletion
- End-to-end table workflow: navigate to page two, edit a user, cancel a follow-up edit, delete the user, verify remaining rows and pagination, then navigate to the final page
- Progress page behavior, including intermediate progress, completion, and restart
- Reading expected text from the main document and both iframes
- Failure screenshot capture
- Critical login and navigation smoke coverage in the separate `BrowserSmokeTest`

The suite is configured through:

```text
selenium-tests/testng.xml
```

All 15 test classes under `src/test/java/com/example/tests/` are listed in the suite.

The `browser-smoke` Maven profile uses `smoke-testng.xml` to run `BrowserSmokeTest` separately against Chrome or Firefox. It checks admin login and navigation to the form, table, and search sections.

TestNG runs test classes in parallel (`parallel="classes"`) with a thread count of four. Tests within a class remain grouped together, while separate feature classes can run concurrently. The form submission and table workflow tests exercise multi-step user journeys in addition to focused behavior checks.

Run these commands from `selenium-tests/` with the React app running at `http://localhost:3000`. The `-Dtest` option selects the listed class or classes instead of the full suite.

| Feature | Test class | Command |
| --- | --- | --- |
| Login and invalid credentials | `LoginTest` | `mvn test -Dtest=LoginTest` |
| Page navigation and role access | `NavigationButtonsTest` | `mvn test -Dtest=NavigationButtonsTest` |
| Form defaults | `FormDefaultsTest` | `mvn test -Dtest=FormDefaultsTest` |
| Form submission and retained selections | `FormSubmissionTest` | `mvn test -Dtest=FormSubmissionTest` |
| Browser alert and alert toggle | `BrowserAlertTest`, `BrowserAlertCheckBoxTest` | `mvn test -Dtest=BrowserAlertTest,BrowserAlertCheckBoxTest` |
| Interest checkboxes | `HobbyCheckBoxTest` | `mvn test -Dtest=HobbyCheckBoxTest` |
| Priority radio buttons | `PriorityRadioButtonsTest` | `mvn test -Dtest=PriorityRadioButtonsTest` |
| Country dropdown | `CountryDropDownTest` | `mvn test -Dtest=CountryDropDownTest` |
| Search filters and results | `SearchTest` | `mvn test -Dtest=SearchTest` |
| Table pagination | `TablePaginationTest` | `mvn test -Dtest=TablePaginationTest` |
| Table editing and deletion | `EditUserTest` | `mvn test -Dtest=EditUserTest` |
| Progress bar | `ProgressTest` | `mvn test -Dtest=ProgressTest` |
| Main document and iframe content | `FramesTest` | `mvn test -Dtest=FramesTest` |
| Failure screenshot capture | `CaptureFailedScreenshotTest` | `mvn test -Dtest=CaptureFailedScreenshotTest` |
| Chrome or Firefox critical-path smoke check | `BrowserSmokeTest` | `mvn -Pbrowser-smoke test -Dbrowser=chrome -Dheadless=true` |

Maven Surefire runs that suite during:

```text
mvn clean test
```

### Screenshots and Reports

On test failure, `BaseTest` captures a PNG screenshot under:

```text
selenium-tests/resources/screenshots/
```

Surefire and TestNG reports are generated under:

```text
selenium-tests/target/surefire-reports/
```

These generated outputs are useful for debugging local and CI failures.

## CI/CD Pipeline

The GitHub Actions workflow is defined in:

```text
.github/workflows/selenium.yml
```

The pipeline runs on:

- Pushes to `main`
- Pull requests targeting `main`
- Published GitHub releases

### UI Test Job

The `UI-tests` job:

1. Checks out the repository.
2. Installs Node.js 24.
3. Installs Temurin Java 21.
4. Runs `npm ci` in `react-app/`.
5. Starts the React app with `npm start`.
6. Waits for `http://localhost:3000` using `wait-on`.
7. Runs the Selenium TestNG suite with `mvn clean test` in `selenium-tests/`.

This job acts as the quality gate for the Docker publishing job.

### Docker Job

The `docker` job depends on `UI-tests`, so Docker images are only built after the automated UI tests pass.

The job:

1. Reads the application version from `react-app/package.json`.
2. Sets up Docker Buildx.
3. Logs in to Docker Hub for non-pull-request events.
4. Builds the Docker image from `react-app/Dockerfile`.
5. Pushes the image for push and release events.
6. Uses GitHub Actions cache for Docker layers.
7. Publishes provenance and SBOM metadata.

Pull request builds validate the Docker image build but do not push images.

## Docker Image

The Dockerfile uses a multi-stage build:

1. `node:24-alpine3.24` builds the React production bundle.
2. `nginx:stable-alpine3.24` serves the compiled static site.

The container exposes port `80`.

### Build Locally

```powershell
docker build -t selenium-webapp:local ./react-app
```

### Run Locally

```powershell
docker run --rm -p 8080:80 selenium-webapp:local
```

Then open:

```text
http://localhost:8080
```

### Published Images

The CI pipeline publishes images to Docker Hub:

```text
dwoneill18/selenium-webapp
```

Each successful push or published release pipeline publishes these tags (pull requests build the image without pushing):

- `latest`
- Git commit SHA, for traceability to the exact source revision
- Application version from `react-app/package.json`, currently `0.1.0`

Example image references:

```text
dwoneill18/selenium-webapp:latest
dwoneill18/selenium-webapp:<git-sha>
dwoneill18/selenium-webapp:0.1.0
```

## Notes for Reviewers

This repository demonstrates:

- End-to-end UI automation against a running web application
- Page Object Model implementation
- Explicit waits and reusable Selenium interaction helpers
- Headless browser execution suitable for CI
- TestNG suite configuration
- Failure artifact capture through screenshots
- CI quality gating before image publication
- Dockerized frontend delivery through Nginx
- Versioned and traceable Docker image tags
