// Declares the package this class belongs to
package com.labcorp.careers.stepdefinitions;

// Imports the Cucumber annotation that marks a method to run before each scenario
import io.cucumber.java.Before;
// Imports the Cucumber annotation that marks a method to run after each scenario
import io.cucumber.java.After;
// Imports our shared driver/wait factory
import com.labcorp.careers.utils.DriverFactory;

// This class hooks into the Cucumber scenario lifecycle to manage the browser session
public class Hooks {

    // Runs automatically before every single Scenario in every feature file
    @Before
    public void setUp() {
        // Forces creation of a brand-new Chrome browser instance for this scenario
        DriverFactory.getDriver();
    }

    // Runs automatically after every single Scenario, even if the scenario failed
    @After
    public void tearDown() {
        // Closes the browser and clears the driver reference to avoid leaking sessions
        DriverFactory.quitDriver();
    }
}
