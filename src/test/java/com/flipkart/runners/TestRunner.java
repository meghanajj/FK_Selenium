package com.flipkart.runners;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/resources/features",
        glue = "com.flipkart.stepdefs",
        plugin = {
                "pretty",
                "html:target/cucumber-reports/report.html",
                "json:target/cucumber-reports/report.json"
        },
        monochrome = true,
        tags = "@smoke"
        // Tags reference:
        // @smoke           → all smoke tests across all pages
        // @regression      → all regression tests
        // @home            → only home page tests
        // @search          → only search page tests
        // @product         → only product page tests
        // @cart            → only cart page tests
        // @checkout        → only checkout page tests
        // @login           → only login page tests
        // @accounts        → only accounts page tests
)
public class TestRunner {
}
