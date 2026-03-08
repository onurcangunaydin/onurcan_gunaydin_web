# Web UI Test Automation Framework

A Selenium-based UI test automation framework for web application testing. Tests the QA job listings workflow on the careers page using the Page Object Model (POM) design pattern.

## Tech Stack

| Technology | Version |
|------------|---------|
| Java | 21 |
| Maven | 3.x |
| Selenium | 4.27.0 |
| TestNG | 7.10.2 |
| Allure | 2.29.1 |
| AspectJ | 1.9.24 |

## Project Structure

```
src/
├── main/java/com/insider/pages/       # Page Object classes
│   ├── BasePage.java                  # Base page with common utilities
│   ├── HomePage.java                  # Home page
│   ├── CareersPage.java              # QA Careers page
│   ├── JobsListPage.java             # Job listings & filters
│   └── LeverApplicationPage.java     # Lever application page
└── test/
    ├── java/com/insider/tests/        # Test classes
    │   ├── BaseTest.java              # Test setup & teardown
    │   └── InsiderJobsTest.java       # QA job listing test scenarios
    └── resources/
        └── testng.xml                 # TestNG suite configuration
```

## Test Scenarios

| # | Test | Severity | Description |
|---|------|----------|-------------|
| 1 | testHomePageIsLoaded | BLOCKER | Navigates to home page, accepts cookies, verifies navbar |
| 2 | testQAJobsFilterAndList | CRITICAL | Filters QA jobs by Istanbul location and verifies job list |
| 3 | testJobDetailsAreCorrect | CRITICAL | Validates position, department, and location for all listed jobs |
| 4 | testViewRoleRedirectsToLever | NORMAL | Clicks "View Role" and verifies redirect to Lever application page |

## Setup

### Prerequisites
- Java 21+
- Maven 3.x
- Chrome or Firefox browser

### Install Dependencies

```bash
mvn clean install -DskipTests
```

## Running Tests

### Run with Chrome (default)

```bash
mvn test
```

### Run with Firefox

```bash
mvn test -Dbrowser=firefox
```

### Generate & Serve Allure Report

```bash
mvn allure:serve
```

### Save Allure Report

```bash
mvn allure:report
```

The report is saved to `target/site/allure-maven-plugin/`.

## Key Features

- **Page Object Model** - Clean separation between page locators and test logic
- **Explicit Waits** - Reliable element interactions with configurable timeouts
- **Screenshot on Failure** - Automatic screenshot capture saved to `target/screenshots/`
- **Allure Reporting** - Detailed test reports with Epic/Feature/Severity annotations
- **Cross-Browser Support** - Chrome (default) and Firefox via TestNG parameter
