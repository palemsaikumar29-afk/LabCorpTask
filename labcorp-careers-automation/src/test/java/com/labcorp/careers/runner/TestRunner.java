// Declares the package this class belongs to
package com.labcorp.careers.runner;

// Imports JUnit's RunWith annotation, used to delegate test execution to another runner
import org.junit.runner.RunWith;
// Imports Cucumber's JUnit runner, which understands .feature files
import io.cucumber.junit.Cucumber;
// Imports the annotation used to configure Cucumber's runtime options
import io.cucumber.junit.CucumberOptions;

// Tells JUnit to run this class using Cucumber instead of standard JUnit test discovery
@RunWith(Cucumber.class)
// Configures where Cucumber finds feature files, step definitions, and how it reports results
@CucumberOptions(
        // Points Cucumber to the folder containing all .feature files (classpath-relative)
        features = "src/test/resources/features",
        // Tells Cucumber which package(s) contain the step definition and hook classes
        glue = {"com.labcorp.careers.stepdefinitions", "com.labcorp.api.stepdefinitions"},
        // Configures output reporting: readable console output plus an HTML report file
        plugin = {
                // "pretty" prints each Gherkin step and its pass/fail result to the console
                "pretty",
                // Generates a browsable HTML report summarizing the run
                "html:target/cucumber-reports/report.html",
                // Generates a machine-readable JSON report for CI tooling
                "json:target/cucumber-reports/report.json"
        },
        // Prints extra details (e.g. step definition snippets) to help debugging
        monochrome = true,
        // Restricts this run to scenarios tagged with @labcorp (matches our feature file)
        tags = "@labcorp"
)
// The class body is intentionally empty; annotations above do all the configuration work
public class TestRunner {
    // No implementation needed: Cucumber's JUnit runner handles execution via reflection
}
