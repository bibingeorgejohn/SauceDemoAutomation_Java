# SauceDemo Java QA Automation Portfolio Project

[![Build Status](https://img.shields.io/badge/build-success-brightgreen.svg)](#)
[![Java Version](https://img.shields.io/badge/Java-11%2F17-orange.svg)](#)
[![Selenium Version](https://img.shields.io/badge/Selenium-4.18.1-green.svg)](#)
[![TestNG](https://img.shields.io/badge/TestNG-7.9.0-blue.svg)](#)
[![Playwright](https://img.shields.io/badge/Playwright-1.42.0-blueviolet.svg)](#)
[![RestAssured](https://img.shields.io/badge/REST_Assured-5.4.0-red.svg)](#)

A clean, production-grade test automation framework designed as a showcase QA portfolio project. It demonstrates automated end-to-end testing against the [SauceDemo](https://www.saucedemo.com) e-commerce website using standard Java and modern automation tools.

---

## 🛠️ Technology Stack & Tools

* **Programming Language**: Java 11
* **UI Testing Engine**: Selenium WebDriver 4
* **Test Runner & Assertions**: TestNG
* **Build Tool & Dependency Management**: Maven
* **Browser Driver Provisioning**: WebDriverManager (for zero-setup browser binary execution)
* **Reporting System**: ExtentReports (premium HTML reporting with inline screenshots)
* **Modern UI Testing (Alternative)**: Microsoft Playwright (Java version)
* **API Testing**: REST Assured
* **Mock Back-End**: JDK Embedded `HttpServer` (enables offline-capable API testing)

---

## 🏗️ Framework Architecture & Design Patterns

The project follows industry-standard structural patterns for robust, clean, and maintainable code:

### 1. Page Object Model (POM)
Separates the UI interaction logic from actual test scripts. Each page has its own class encapsulating page elements (locators) and functional actions:
* `BasePage`: General wrapper methods for Selenium functions (explicit waits, custom element interaction logging, state checks).
* `LoginPage`, `InventoryPage`, `CartPage`, `CheckoutStepOnePage`, `CheckoutStepTwoPage`, `CheckoutCompletePage`: Page objects corresponding to user steps in SauceDemo.

### 2. Thread-Safe Execution (`ThreadLocal`)
WebDriver instances are stored in Java's `ThreadLocal` variables inside `BaseTest`. This makes the framework natively compatible with multi-threaded parallel test executions without browser collision.

### 3. Dynamic Screenshot Capturing & Logging
An `ITestListener` (`TestListener`) intercepts TestNG test lifecycles:
* Successful tests log clean status markers.
* Failed tests dynamically snap the web browser viewport, encode it as a **Base64** string, and embed the screenshot *directly* into the single HTML report. (No relative file-path breaks when sharing reports!).

### 4. Config-Driven Test execution
Settings like base URL, timeouts, credentials, and browser selection are maintained in a central `src/main/resources/config.properties` file and accessed programmatically via `ConfigReader`.

---

## 📂 Project Directory Layout

```
SauceDemoAutomation_Java/
├── pom.xml                               # Maven project dependencies and plug-ins
├── README.md                             # Project documentation
├── reports/                              # Auto-generated execution reports
│   └── extent-report.html                # Standalone interactive HTML report
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── saucedemo/
│   │   │           ├── pages/            # Page Object Model pattern classes
│   │   │           └── utils/            # Config reader and report managers
│   │   └── resources/
│   │       └── config.properties         # Environment configuration properties
│   └── test/
│       ├── java/
│       │   └── com/
│       │       └── saucedemo/
│       │           ├── tests/            # Selenium TestNG test suites
│       │           ├── listeners/        # Test lifecycle listeners (Screenshots & ExtentReports)
│       │           └── examples/         # Playwright & REST Assured showcase examples
│       └── resources/
│           └── testng.xml                # TestNG execution suites & class registers
```

---

## 🚀 Installation & Getting Started

### Pre-requisites
1. **JDK 11** (or higher) installed on your machine.
2. **Maven 3.x** installed and configured in your path.
3. Web browser installed (Chrome, Firefox, or Edge).

### Setup Steps
1. Clone this repository to your local machine:
   ```bash
   git clone <repository-url>
   cd SauceDemoAutomation_Java
   ```
2. Fetch dependencies and verify compilation:
   ```bash
   mvn clean compile
   ```

---

## 🏃 Run the Automation Suites

### Running UI & API Tests Together (Default Suite)
The default suite executes the 4 Selenium UI tests, 1 Playwright UI test, and 2 REST Assured API tests. By default, it runs in **headless Chrome** mode for stability and headless environments (e.g. CI/CD pipelines).

```bash
mvn clean test
```

### Run Tests in Headed Mode (Visible Browser UI)
To watch the browser navigate and interact with SauceDemo, pass the system property `-Dheadless=false`:

```bash
mvn clean test -Dheadless=false
```

### Changing Default Browser
To run tests in a different browser, modify the `browser` value inside `src/main/resources/config.properties`:
```properties
browser=firefox   # Options: chrome, firefox, edge
```

---

## 📊 Viewing the Test Report

After the execution completes, the framework generates a visual standalone HTML test report.

* **Report Location**: `[ProjectRoot]/reports/extent-report.html`
* **Opening Report**: Double-click `extent-report.html` to open it in any web browser.

**Key Features of the Report:**
* **Dashboard Overview**: Success/Failure ratios, environment specs, and timings.
* **Granular Logs**: Step-by-step logs for each page transition and assertion.
* **Inline Screenshots**: View screenshots taken at the exact millisecond of failure (if any fail) directly embedded inside the HTML page.
