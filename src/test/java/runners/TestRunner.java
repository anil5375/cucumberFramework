package runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;


    @CucumberOptions(
            // Add the Extent Reports plugin here
            plugin = {"pretty",
                    "html:target/cucumber-reports/cucumber.html",
                    "json:target/cucumber-reports/cucumber.json",
                    "tech.grasshopper.extentreports.cucumber.adapter.ExtentCucumberAdapter:"
            },
            features = "src/test/resources/features",
            glue = {"stepdefinitions", "hooks"},
            tags = "@SmokeTest or @RegressionTest", // Example tags
            dryRun = false,
            monochrome = true
    )

    public class TestRunner extends AbstractTestNGCucumberTests {

    }

