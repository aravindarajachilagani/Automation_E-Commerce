# DemoWebShop_Testing_Assignment

**What is included**
- Selenium + Java + TestNG project
- Page Object Model under src/main/java/pages
- Utilities under src/main/java/utils
- Tests under src/test/java/tests
- testdata.csv sample
- screenshots/ (failure screenshots will be saved here)
- report.txt (placeholder for execution summary)

**How to run**

1. Navigate to project root and run:
   ```
   mvn clean test
   ```
3. Tests run with TestNG and the suite file `testng.xml`.

**Notes**
- Chrome will be launched using WebDriverManager.
- Update testdata.csv with your registration data if needed.
- Failure screenshots will be saved into `screenshots/`.
