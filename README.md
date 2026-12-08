# Lesson 30 – Capstone: Automation Framework

**Done = a complete automation framework for SauceDemo — Page Object Model, data-driven tests, Extent Reports, parallel runs (Chrome + Edge) and GitHub Actions CI.**

## What is inside
- `Base/BaseTest.java` — browser setup/teardown; the wait is created once and reused
- `Pages/Loginpage.java`, `Pages/Productpage.java` — Page Object Model (one class per page)
- `tests/LoginTests.java` — data-driven login tests (same test, many data sets)
- `utils/ExcelUtils.java` — reads test data from Excel with Apache POI
- `Listener/ExtentListener.java` — creates an HTML report with pass/fail summary
- `testng.xml` — runs Chrome and Edge in parallel
- `.github/workflows/ci.yml` — GitHub Actions runs the suite on every push and uploads the report

## Test data
`src/test/resources/Testdata/Logindata.xlsx`, sheet "Logindata", 4 columns:
`testCase | username | password | expected` (expected = success / locked / error).
Blank cells stay truly blank.

## How to run
mvn test

Or right-click `testng.xml` → Run in IntelliJ.

## Report
After a run, open `test-output/ExtentReport.html`. In CI, the report is uploaded as the `test-report` artifact on every push.

## What I learned
- A framework is many small pieces working together: POM keeps locators in one place, Excel data keeps tests short, reports make results easy to share.
- Parallel runs cut the total run time — Chrome and Edge test at the same time.
- CI catches problems on every push, before anyone has to run tests by hand.
- This capstone combines Lessons 10, 13, 14, 16, 17 and 23 into one project I can show in interviews