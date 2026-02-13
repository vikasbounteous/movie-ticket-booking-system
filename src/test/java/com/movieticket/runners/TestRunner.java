package com.movieticket.runners;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "classpath:features",
        glue = {
                "com.movieticket.stepdefinitions",
                "com.movieticket.hooks"
        },
        plugin = {
                "pretty",
                "html:target/report.html"
        },
        monochrome = true,
        dryRun = false
)
public class TestRunner {
}
