# QA Automation Framework

A comprehensive test automation framework supporting UI, API, and Mobile testing with Selenium, Cucumber, REST Assured, and Appium.

## Table of Contents

- [Project Overview](#project-overview)
- [Features](#features)
- [Tech Stack](#tech-stack)
- [Project Structure](#project-structure)
- [Prerequisites](#prerequisites)
- [Installation](#installation)
- [Configuration](#configuration)
- [Running Tests](#running-tests)
- [Test Reports](#test-reports)
- [Project Structure Details](#project-structure-details)
- [API Testing](#api-testing)
- [Mobile Testing](#mobile-testing)
- [Contributing](#contributing)

## Project Overview

This framework is designed to automate testing for:
1. **UI Testing** - Web application testing using Selenium and Cucumber
2. **API Testing** - REST API testing using REST Assured
3. **Mobile Testing** - Android application testing using Appium

The framework follows industry best practices including the Page Object Model (POM) design pattern, parallel test execution, and comprehensive reporting.

## Features

✅ **Selenium WebDriver** - Web browser automation  
✅ **Cucumber & Gherkin** - BDD test scenarios  
✅ **Page Object Model** - Maintainable UI test code  
✅ **Multi-browser Support** - Chrome and Firefox (configurable)  
✅ **Parallel Execution** - Run tests simultaneously  
✅ **REST Assured** - API testing framework  
✅ **Appium** - Mobile application testing  
✅ **Test Data Management** - CSV-based test data  
✅ **Configuration Management** - Externalized configuration  
✅ **Comprehensive Reporting** - HTML and JSON reports  
✅ **Screenshot on Failure** - Automated screenshot capture  
✅ **Logging** - Detailed execution logs  

## Tech Stack

- **Java 11+** - Programming language
- **Selenium 4.15.0** - Web browser automation
- **Cucumber 7.14.0** - BDD framework
- **TestNG 7.8.1** - Test execution framework
- **REST Assured 5.3.2** - API testing
- **Appium 8.5.0** - Mobile automation
- **Maven 3.6+** - Build and dependency management
- **WebDriverManager 5.6.3** - Driver management
- **Log4j & SLF4J** - Logging

## Project Structure

```
selenium/
├── src/
│   ├── main/
│   │   └── java/
│   │       └── com/automation/
│   │           ├── framework/
│   │           │   ├── core/
│   │           │   │   ├── DriverManager.java
│   │           │   │   └── BasePage.java
│   │           │   ├── config/
│   │           │   │   └── ConfigManager.java
│   │           │   ├── pages/
│   │           │   │   ├── LoginPage.java
│   │           │   │   ├── ProductsPage.java
│   │           │   │   ├── CartPage.java
│   │           │   │   ├── CheckoutStepOnePage.java
│   │           │   │   ├── CheckoutStepTwoPage.java
│   │           │   │   └── OrderCompletionPage.java
│   │           │   └── utils/
│   │           │       ├── CSVDataReader.java
│   │           │       └── ScreenshotUtil.java
│   │           ├── api/
│   │           └── mobile/
│   │
│   └── test/
│       ├── java/
│       │   └── com/automation/
│       │       ├── ui/
│       │       │   ├── stepDefinitions/
│       │       │   │   ├── LoginStepDefinitions.java
│       │       │   │   └── CheckoutStepDefinitions.java
│       │       │   └── runners/
│       │       │       ├── LoginTestRunner.java
│       │       │       ├── CheckoutTestRunner.java
│       │       │       └── UITestRunner.java
│       │       ├── api/
│       │       │   └── tests/
│       │       │       └── SimpleBooksAPITest.java
│       │       └── mobile/
│       │           └── tests/
│       │               └── SauceDemoMobileTest.java
│       │
│       └── resources/
│           ├── config/
│           │   └── config.properties
│           ├── features/
│           │   ├── login.feature
│           │   └── checkout.feature
│           └── testdata/
│               ├── loginTestData.csv
│               └── checkoutTestData.csv
│
├── test-reports/
│   ├── screenshots/
│   └── cucumber-report.html
├── pom.xml
├── testng.xml
└── README.md
```

## Prerequisites

- **Java Development Kit (JDK)** 11 or higher
- **Maven** 3.6.0 or higher
- **Git** (for version control)
- **Chrome/Firefox** browsers installed locally
- **Android Studio/Emulator** (optional, for mobile testing)
- **Appium Server** (optional, for mobile testing)

## Installation

### 1. Clone the Repository
```bash
git clone https://github.com/yourusername/qa-automation-framework.git
cd qa-automation-framework
```

### 2. Install Dependencies
```bash
mvn clean install
```

This command will download all required dependencies specified in `pom.xml`.

### 3. Verify Installation
```bash
java -version
mvn -version
```

## Configuration

### 1. Configure Browser and URL

Edit `src/test/resources/config/config.properties`:

```properties
# Application URLs
base.url=https://www.saucedemo.com/

# Browser Configuration (chrome or firefox)
browser=chrome

# Timeout Settings (in seconds)
implicit.wait=10
explicit.wait=15
page.load.timeout=30

# Parallel Execution
parallel.threads=4

# Screenshot on Failure
take.screenshot.on.failure=true
```

### 2. Test Data Files

Test data is stored in CSV format:

**loginTestData.csv** - Contains login credentials for data-driven tests
**checkoutTestData.csv** - Contains checkout information for multiple test runs

## Running Tests

### 1. Run All Tests
```bash
mvn clean test
```

### 2. Run Specific Test Suite
```bash
# Run only UI tests
mvn clean test -Dtest=UITestRunner

# Run only API tests
mvn clean test -Dtest=SimpleBooksAPITest

# Run only Login tests
mvn clean test -Dtest=LoginTestRunner

# Run only Checkout tests
mvn clean test -Dtest=CheckoutTestRunner
```

### 3. Run Tests with Chrome Browser
```bash
mvn clean test -Dbrowser=chrome
```

### 4. Run Tests with Firefox Browser
```bash
mvn clean test -Dbrowser=firefox
```

### 5. Run Tests Using TestNG
```bash
mvn clean test -f testng.xml
```

### 6. Run Specific Feature File
```bash
mvn clean test -Dcucumber.options="src/test/resources/features/login.feature"
```

## Test Reports

After test execution, reports are generated in multiple formats:

### HTML Report
```
test-reports/cucumber-report.html
```
Open this file in a web browser to view detailed test results.

### JSON Report
```
target/cucumber-report.json
```
Can be used by external tools for further analysis.

### JUnit Report
```
target/cucumber-report.xml
```
Compatible with CI/CD tools like Jenkins.

### Screenshots
Failed test screenshots are automatically saved to:
```
test-reports/screenshots/
```

## Project Structure Details

### Framework Core

#### DriverManager.java
Manages WebDriver initialization and lifecycle:
- Initializes Chrome/Firefox based on configuration
- Manages ThreadLocal WebDriver instance for parallel execution
- Provides methods to quit and close drivers

#### BasePage.java
Base class for all page objects with common methods:
- Element wait utilities (visibility, clickability)
- Click, send keys, and text retrieval methods
- URL and page title verification
- Common assertions and waits

#### ConfigManager.java
Reads and manages configuration properties:
- Properties file loading
- Configuration access methods
- Default value handling

#### CSVDataReader.java
Reads test data from CSV files:
- Parses CSV files into list of maps
- Supports column-based data retrieval

#### ScreenshotUtil.java
Captures screenshots on test failure:
- Saves screenshots with timestamps
- Base64 encoding for report embedding

### Page Objects

All page objects extend `BasePage` and implement the Page Object Model pattern:

- **LoginPage** - Login functionality
- **ProductsPage** - Product browsing and cart operations
- **CartPage** - Cart management
- **CheckoutStepOnePage** - Customer information collection
- **CheckoutStepTwoPage** - Order review and summary
- **OrderCompletionPage** - Order completion verification

### Test Execution

#### UI Tests
- **Scenario 1**: Login with invalid credentials (4 data sets)
- **Scenario 2**: Complete checkout flow (4 data sets)

#### API Tests
Tests for Simple Books API including:
- GET /status - Verify API status
- GET /books - List available books
- GET /books/{id} - Get book details
- POST /register - User registration
- POST /orders - Submit orders
- GET /orders - List user orders
- PATCH /orders/{id} - Update orders
- DELETE /orders/{id} - Delete orders

#### Mobile Tests
Android app testing including:
- Positive login scenario
- Negative login scenario (invalid credentials)
- Empty credentials validation

## API Testing

### Simple Books API
Base URL: `https://simple-books-api.glitch.me`

The framework tests all major API operations:

1. **GET /status** - Check API status
2. **GET /books** - Retrieve list of books
3. **GET /books/{bookId}** - Get specific book details
4. **POST /register** - Register new user and get access token
5. **POST /orders** - Submit new order
6. **GET /orders** - Retrieve user's orders
7. **PATCH /orders/{orderId}** - Update order details
8. **DELETE /orders/{orderId}** - Delete order

## Mobile Testing

### Appium Setup

1. Install Appium:
```bash
npm install -g appium
```

2. Start Appium Server:
```bash
appium
```

3. Download Android Sample App:
   - Download from: https://github.com/saucelabs/sample-app-mobile/releases/download/2.7.1/Android.SauceLabs.Mobile.Sample.app.2.7.1.apk
   - Place in: `src/test/resources/apps/`

4. Update config.properties with Android device details:
```properties
mobile.device.name=emulator-5554
mobile.platform=Android
appium.server.url=http://127.0.0.1:4723
```

5. Run Mobile Tests:
```bash
mvn clean test -Dtest=SauceDemoMobileTest
```

## Parallel Test Execution

The framework supports parallel execution at multiple levels:

### 1. Scenario Level Parallelism
Cucumber scenarios run in parallel using TestNG @DataProvider

### 2. Test Method Level Parallelism
Configure in testng.xml:
```xml
<suite parallel="methods" thread-count="4">
```

### 3. Maven Surefire Configuration
Configured in pom.xml:
```xml
<parallel>methods</parallel>
<threadCount>4</threadCount>
```

## Best Practices Implemented

1. **Page Object Model** - Separates page elements from test logic
2. **Configuration Management** - Externalized configuration
3. **Test Data Management** - CSV-based test data
4. **Logging & Reporting** - Comprehensive logging and HTML reports
5. **Screenshot on Failure** - Automatic screenshot capture
6. **Wait Strategies** - Proper implicit and explicit waits
7. **ThreadLocal Usage** - Supports parallel execution
8. **DRY Principle** - Reusable base classes and utilities
9. **Meaningful Assertions** - Clear assertion messages
10. **Exception Handling** - Proper error handling and logging

## Continuous Integration

### Jenkins Integration

1. Create a new Jenkins job
2. Configure SCM with Git repository URL
3. Set build triggers (e.g., on commit)
4. Build step:
```bash
clean test
```
5. Post-build actions:
   - Publish HTML reports: `test-reports/cucumber-report.html`
   - Publish JUnit test result: `target/cucumber-report.xml`

## Troubleshooting

### WebDriver Not Found
```bash
mvn clean install
```

### Port Already in Use (Appium)
Change Appium server port:
```bash
appium -p 4724
```

### Timeout Issues
Increase wait times in config.properties:
```properties
implicit.wait=20
explicit.wait=30
```

### Screenshot Path Issues
Ensure `test-reports/screenshots/` directory exists:
```bash
mkdir -p test-reports/screenshots
```

## Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/improvement`)
3. Commit your changes (`git commit -am 'Add new feature'`)
4. Push to the branch (`git push origin feature/improvement`)
5. Create a Pull Request

## License

This project is licensed under the MIT License - see the LICENSE file for details.

## Contact & Support

For issues, questions, or suggestions, please create an issue in the repository.

---

**Last Updated**: April 2026
**Framework Version**: 1.0.0
