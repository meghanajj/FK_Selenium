# Flipkart Automation Framework
Selenium + Cucumber + Java | Page Object Model

## Project Structure
```
flipkart-automation/
├── pom.xml
└── src/
    ├── main/java/com/flipkart/
    │   ├── config/
    │   │   ├── config.properties       # Browser, URL, wait configs
    │   │   └── ConfigReader.java       # Reads config.properties
    │   ├── pages/
    │   │   ├── BasePage.java           # Common Selenium helper methods
    │   │   ├── HomePage.java           # Flipkart home page
    │   │   ├── SearchResultsPage.java  # Search results page
    │   │   └── ProductPage.java        # Product detail page
    │   └── utils/
    │       └── DriverManager.java      # WebDriver setup & teardown
    └── test/
        ├── java/com/flipkart/
        │   ├── stepdefs/
        │   │   └── FlipkartSearchSteps.java  # Cucumber step definitions
        │   └── runners/
        │       └── TestRunner.java           # Cucumber test runner
        └── resources/features/
            └── FlipkartSearch.feature        # Gherkin test scenarios
```

## Prerequisites
- JDK 21
- Maven 3.8+
- Google Chrome (latest)
- IntelliJ IDEA with Cucumber for Java plugin

## Setup Steps
1. Open IntelliJ IDEA → File → Open → select `flipkart-automation` folder
2. Wait for Maven to download all dependencies
3. Install IntelliJ plugin: Settings → Plugins → search "Cucumber for Java"

## Running Tests

### From IntelliJ
Right-click `TestRunner.java` → Run

### From Terminal
```bash
# Run smoke tests
mvn test

# Run regression tests (edit tags in TestRunner.java or pass via command line)
mvn test -Dcucumber.filter.tags="@regression"

# Run all tests
mvn test -Dcucumber.filter.tags="@smoke or @regression"
```

## Configuration
Edit `src/main/java/com/flipkart/config/config.properties`:
```
browser=chrome          # chrome or firefox
url=https://www.flipkart.com
implicit.wait=10        # seconds
explicit.wait=15        # seconds
headless=false          # true to run without browser UI
```

## Reports
After test run, HTML report is generated at:
`target/cucumber-reports/report.html`

## Tags
| Tag         | Description              |
|-------------|--------------------------|
| @smoke      | Critical happy-path tests |
| @regression | Full regression suite     |
