Selenium Automation Project
Overview

This project contains automated test scripts for web applications using Selenium WebDriver with Java. It demonstrates functional, regression, and API testing (if applicable) in a structured and maintainable framework.

Project Structure
SeleniumAutomationProject/
├── src/                   # Source code (Java classes for test scripts)
│   ├── main/
│   └── test/
├── lib/                   # External libraries (.jar files)
├── testdata/              # Test data files (Excel, JSON, CSV)
├── reports/               # Test execution reports
├── screenshots/           # Screenshots captured during test failures
├── pom.xml or build.gradle # If using Maven or Gradle
└── README.md              # Project documentation
Technologies Used

Language: Java

Test Automation: Selenium WebDriver

Test Framework: TestNG / JUnit

Build Tool: Maven / Gradle (optional)

Version Control: Git + GitHub

IDE: Eclipse

Features Implemented

Automated test cases for login and Adding new customer

Data-driven testing for with different credentials using Excel / CSV

Automated screenshot capture on test failure

Reports generation using TestNG reports / ExtentReports

Prerequisites

Java JDK 11 or above

Eclipse IDE

Maven 

Git installed for version control

How to Set Up

Clone the repository

git clone https://github.com/Stack-Mohammad-Adil/SeleniumAutomationProject.git

Import into Eclipse

File → Import → Existing Maven Project / Existing Java Project → Select the project folder

Add external libraries

Add Selenium, TestNG, and other required .jar files in lib/ folder or configure via Maven pom.xml

Set up test data

Place Excel / JSON / CSV files inside testdata/ folder

Run tests

Right-click the testng.xml (or test class) → Run As → TestNG Test

How to Contribute

Fork the repository

Create a branch for your feature: git checkout -b feature-name

Commit your changes: git commit -m "Add new feature"

Push to your branch: git push origin feature-name

Create a Pull Request

Screenshots / Reports

Screenshots of failed tests are stored in screenshots/

TestNG reports are stored in reports/

Contact

GitHub: https://github.com/Stack-Mohammad-Adil

Notes

Ensure your browser drivers (ChromeDriver / GeckoDriver) match your browser version

Keep test data updated for accurate test execution
