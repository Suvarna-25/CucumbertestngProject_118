package com.rscodelabs.runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/resources/features",
        glue = "com/rscodelabs/stepdefinitions",
        tags = "@OrderPlacement",
        plugin = {"pretty","html:target/cucumber.reports.html"},
        monochrome = true
)
public class TestRunner extends AbstractTestNGCucumberTests {

}
