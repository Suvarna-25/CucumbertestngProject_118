package com.rscodelabs.stepdefinitions;

import io.cucumber.java.*;


public class Hooks {

    @Before
    public void setUp() {
        utils.Driverfactory.initDriver("chrome");
        // Launch browser before each scenario
    }

    @After
    public void tearDown(Scenario scenario) {

        if (scenario.isFailed()) {
            System.out.println("FAILED: " + scenario.getName());
        } else {
            System.out.println("PASSED: " + scenario.getName());
        }

        utils.Driverfactory.quitDriver();
        // Close browser after each scenario
    }
}