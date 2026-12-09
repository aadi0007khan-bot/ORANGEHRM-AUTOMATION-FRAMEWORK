# OrangeHRM Automation Testing Framework

**QA Automation Project | Java | Selenium WebDriver | TestNG | Maven | Jenkins**

## About Me

I am a QA Automation Engineer with 3+ years of experience in Software Testing, specializing in Java, Selenium WebDriver, TestNG, and API Testing.

My experience and technical focus include designing automation test scripts, developing reusable framework components, validating end-to-end application workflows, identifying defects, debugging failures, and executing automated test suites.

This project demonstrates my practical automation skills through a Java-based Selenium framework built for the OrangeHRM application.

## Project Overview

The OrangeHRM Automation Framework is designed to automate key HR application workflows using Selenium WebDriver, Java, and TestNG.

The framework follows the **Page Object Model (POM)** design pattern to improve maintainability, reusability, and separation of test logic from page-level interactions.

## Key Features

- Java-based Selenium WebDriver automation.
- Page Object Model (POM) implementation.
- TestNG test execution and assertions.
- Maven dependency and build management.
- Reusable WebDriver and utility classes.
- Explicit waits for dynamic web elements.
- ExtentReports test reporting.
- REST Assured API testing setup.
- Jenkins-based CI test execution.
- Git and GitHub version control.

## Application Modules Covered

| Module | Test Coverage |
|---|---|
| Login | Login workflow validation |
| Admin | Admin user workflow |
| Dashboard | Dashboard navigation and logout |
| Leave | Leave module navigation |
| PIM | Employee module navigation |
| Recruitment | Recruitment module navigation |

## Framework Architecture

The project uses a maintainable automation structure based on Page Object Model.

**Framework components:**

- **Base Classes:** Common test setup and browser initialization.
- **Page Classes:** Page locators and reusable application actions.
- **Test Classes:** Test scenarios and validations.
- **Utilities:** Reusable helper methods and WebDriver utilities.
- **TestNG:** Test execution and assertions.
- **Maven:** Dependency management and build execution.
- **ExtentReports:** Test execution reporting.

## Technology Stack

| Technology | Version / Purpose |
|---|---|
| Java | 21 |
| Selenium WebDriver | 4.54.0 |
| TestNG | 7.11.0 |
| Maven | Build Management |
| REST Assured | 5.4.0 |
| ExtentReports | 5.1.2 |
| Apache POI | 5.4.0 |
| Jenkins | CI Execution |
| Git & GitHub | Version Control |
| Eclipse | IDE |

## Jenkins CI Execution

The project is configured to execute the Maven test suite through Jenkins.

**Latest recorded execution: December 8, 2026**

| Metric | Result |
|---|---:|
| Total Tests | 6 |
| Passed | 5 |
| Failed | 1 |
| Jenkins Result | UNSTABLE |

**Failure Analysis**

The Admin user creation test encountered a Selenium TimeoutException while waiting for the expected employee autocomplete option `Siva Test`.

This demonstrates practical experience in analyzing automation failures, investigating dynamic UI elements, and identifying test data dependencies.
## Jenkins CI Execution

- Build: #20
- Total Test Cases: 6
- Passed: 5
- Failed: 1
- Skipped: 0
- Build Status: UNSTABLE

### Known Issue

Admin user creation test may fail when the
selected employee is unavailable in the shared
OrangeHRM demo environment.

This is caused by shared test data that can be
modified or deleted by other users.

## How to Run the Project

**1. Clone the repository**

```bash
git clone https://github.com/aadi0007khan-bot/ORANGEHRM-AUTOMATION.FRAMEWORK.git
```

**2. Navigate to the project directory**

```bash
cd ORANGEHRM-AUTOMATION.FRAMEWORK
```

**3. Execute the test suite**

```bash
mvn clean test
```

**Prerequisites**

- Java 21
- Maven
- Git
- Chrome browser

## Project Status

- UI automation implemented for the listed modules.
- Page Object Model framework implemented.
- TestNG execution configured.
- ExtentReports integrated.
- Jenkins job configured and execution verified.
- REST Assured API automation is an ongoing improvement area.

## Future Enhancements

- Expand API automation test coverage.
- Improve test data management.
- Add more positive and negative test scenarios.
- Improve automation stability and exception handling.
- Enhance Jenkins reporting and CI execution.

## Application Under Test

[OrangeHRM Demo Application](https://opensource-demo.orangehrmlive.com/)

## Author

**ADIL MOHD. KHAN**  
QA Automation Engineer | Java | Selenium | TestNG | API Testing

**GitHub Profile:**  
https://github.com/aadi0007khan-bot

**Project Repository:**  
https://github.com/aadi0007khan-bot/ORANGEHRM-AUTOMATION.FRAMEWORK
