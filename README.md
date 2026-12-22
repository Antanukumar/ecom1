# 🛒 Amazon E-Commerce Automation Framework

![Java](https://img.shields.io/badge/Java-17-orange)
![Selenium](https://img.shields.io/badge/Selenium-WebDriver-green)
![TestNG](https://img.shields.io/badge/TestNG-Testing-red)
![Maven](https://img.shields.io/badge/Maven-Build-blue)
![Automation](https://img.shields.io/badge/Automation-Testing-brightgreen)

## 📌 Project Overview

The **Amazon E-Commerce Automation Framework** is a web application automation testing project developed using Java, Selenium WebDriver, TestNG, and Maven.

The primary objective is to automate important e-commerce workflows on Amazon, including login navigation, product search, product selection, cart operations, and other user interactions.

The framework follows the **Page Object Model (POM)** design pattern to improve code reusability, maintainability, scalability, and readability.

## 🎯 Project Objectives

- Automate important Amazon e-commerce workflows.
- Implement Selenium WebDriver with Java.
- Use TestNG for test execution and assertions.
- Apply the Page Object Model design pattern.
- Implement explicit waits for dynamic web elements.
- Maintain reusable utility methods.
- Generate test execution reports.
- Follow automation testing best practices.

## 🛠️ Technology Stack

| Technology | Purpose |
|---|---|
| Java | Programming language |
| Selenium WebDriver | Browser automation |
| TestNG | Test execution and assertions |
| Maven | Dependency and build management |
| WebDriverManager | Browser driver management |
| Apache POI | Excel test data handling |
| ExtentReports | HTML test reporting |
| Log4j2 | Logging |
| REST Assured | API testing (if implemented) |
| Jackson | JSON processing (if implemented) |
| Git & GitHub | Version control |

## 🏗️ System Architecture

The framework follows a layered architecture using the Page Object Model.

### Architecture Diagram

```mermaid
flowchart TB
    A["TestNG Test Layer<br/>AmazonTest.java"]
    B["Page Object Layer<br/>LoginPage | HomePage | SearchPage"]
    C["Utility Layer<br/>WaitUtils | ExcelUtils | ScreenshotUtils"]
    D["Selenium WebDriver Layer<br/>WebDriver | WebDriverWait | Actions"]
    E["Browser Layer<br/>Chrome Browser"]
    F["Amazon E-Commerce Website"]
    G["Test Data Layer<br/>Excel | Properties | JSON"]
    H["Reporting Layer<br/>TestNG Reports | ExtentReports"]
    I["Logging Layer<br/>Log4j2"]
    J["Maven Build Management<br/>pom.xml"]
    K["Execution Results<br/>PASS | FAIL | SKIP"]

    A --> B
    B --> C
    B --> D
    C --> G
    D --> E
    E --> F
    A --> H
    A --> I
    J --> A
    H --> K
```

### Architecture Explanation

**1. TestNG Test Layer**

- Contains test classes and test methods.
- Executes test scenarios.
- Performs assertions to validate actual and expected results.
- Manages test execution using TestNG annotations.

**2. Page Object Layer**

- Contains individual page classes.
- Stores web element locators and page actions.
- Separates test logic from page implementation.
- Improves code reusability and maintainability.

**3. Utility Layer**

Contains reusable helper methods such as:

- Explicit wait utilities.
- Excel data reading.
- Screenshot capturing.
- Configuration reading.
- Common browser operations.

**4. Selenium WebDriver Layer**

- Communicates with the browser.
- Locates web elements.
- Performs clicks, typing, scrolling, and other interactions.
- Handles synchronization using explicit waits.

**5. Browser Layer**

- Executes automation scripts in Chrome.
- Displays browser interactions.
- Communicates with the Amazon website.

**6. Test Data Layer**

Stores test data separately from automation code.

Examples:

- Excel files.
- Properties files.
- JSON test data.

**7. Reporting and Logging Layer**

- Records test execution results.
- Generates HTML reports when ExtentReports is configured.
- Maintains execution logs using Log4j2.

**8. Maven Build Management**

- Manages project dependencies.
- Compiles Java code.
- Executes TestNG tests through Maven Surefire.
- Supports repeatable test execution.

## 🔄 Framework Execution Workflow

```mermaid
flowchart TD
    A["Start Test Execution"]
    B["Maven / TestNG"]
    C["Initialize WebDriver"]
    D["Open Amazon Website"]
    E["Load Test Data"]
    F["Call Page Object Methods"]
    G["Perform Selenium Actions"]
    H["Validate Expected Results"]
    I{"Test Passed?"}
    J["Capture PASS Result"]
    K["Capture Failure Details"]
    L["Generate Report"]
    M["Close Browser"]

    A --> B --> C --> D --> E --> F --> G --> H --> I
    I -->|Yes| J --> L
    I -->|No| K --> L
    L --> M
```

## 📂 Project Structure

```text
ecom1/
│
├── src/
│   ├── main/
│   │   └── java/
│   │
│   └── test/
│       ├── java/
│       │   └── org/example/
│       │       ├── base/
│       │       │   └── BaseTest.java
│       │       │
│       │       ├── pages/
│       │       │   ├── LoginPage.java
│       │       │   ├── HomePage.java
│       │       │   └── SearchPage.java
│       │       │
│       │       ├── tests/
│       │       │   └── AmazonTest.java
│       │       │
│       │       ├── utilities/
│       │       │   ├── WaitUtils.java
│       │       │   ├── ExcelUtils.java
│       │       │   └── ScreenshotUtils.java
│       │       │
│       │       └── listeners/
│       │           └── TestListener.java
│       │
│       └── resources/
│           ├── testdata/
│           │   └── testdata.xlsx
│           └── log4j2.xml
│
├── reports/
├── test-output/
├── testng.xml
├── pom.xml
└── README.md
```

*This is the proposed framework structure. Keep only the files and features that are actually implemented in your repository.*

## 🧪 Test Scenarios

| Test ID | Test Scenario | Expected Result |
|---|---|---|
| TC_001 | Launch Amazon website | Website opens successfully |
| TC_002 | Verify homepage title | Correct page title is displayed |
| TC_003 | Verify account navigation | Sign-in page opens |
| TC_004 | Enter registered email | Email field accepts input |
| TC_005 | Search for a product | Relevant products are displayed |
| TC_006 | Select a product | Product details page opens |
| TC_007 | Add product to cart | Product is added successfully |
| TC_008 | Verify cart details | Correct product details are displayed |

**Note:** Login verification may involve CAPTCHA, password, OTP, or other security checks. Do not hardcode credentials or bypass Amazon's security mechanisms. Use an authorized test account and handle verification manually when required.

## ⚙️ Prerequisites

Before running the project, install:

- Java JDK 17 or a compatible configured JDK.
- IntelliJ IDEA or Eclipse.
- Apache Maven.
- Google Chrome.
- Git.

Verify your installations:

```bash
java -version
mvn -version
git --version
```

## 🚀 Installation and Setup

**Step 1: Clone the repository**

```bash
git clone https://github.com/Antanukumar/ecom1.git
```

**Step 2: Open the project**

Open the cloned `ecom1` folder in IntelliJ IDEA.

**Step 3: Configure Maven**

Allow IntelliJ IDEA to load and download Maven dependencies.

**Step 4: Update project dependencies**

```bash
mvn clean install
```

**Step 5: Execute tests**

```bash
mvn test
```

Or execute the TestNG suite:

```bash
mvn test -DsuiteXmlFile=testng.xml
```

## 📊 Reports

Test execution results can be viewed through:

- TestNG default reports.
- ExtentReports HTML reports, if configured.
- Execution logs.
- Failure screenshots, if configured.

Typical report locations:

```text
test-output/
reports/
```

## 💡 Key Automation Concepts

- Selenium WebDriver.
- Page Object Model (POM).
- TestNG annotations.
- Assertions and validations.
- Explicit waits.
- Dynamic XPath and CSS selectors.
- Maven dependency management.
- Data-driven testing.
- Screenshot handling.
- Logging and reporting.
- Reusable automation methods.

## 🔮 Future Enhancements

- Implement complete Page Object Model architecture.
- Add data-driven testing using Apache POI.
- Integrate ExtentReports.
- Add automated screenshots on test failures.
- Implement cross-browser testing.
- Integrate API testing using REST Assured.
- Configure Jenkins CI/CD pipeline.
- Execute tests using Selenium Grid.

## 👨‍💻 Author

**Antanu Kumar Thakur**

Aspiring QA Automation Engineer | Software Tester

**Technical Skills:** Java | Selenium WebDriver | TestNG | Maven | SQL | Manual Testing | API Testing

- GitHub: [Antanukumar](https://github.com/Antanukumar)
- LinkedIn: [Antanu Kumar](https://www.linkedin.com/in/antanu-kumar-ab99752b7/)

---

⭐ If you find this project useful, feel free to explore the repository and share feedback.

**Learning. Practicing. Automating. Improving.** 🚀
