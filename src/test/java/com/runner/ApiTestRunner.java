package com.runner;

import org.junit.runner.RunWith;
import cucumber.api.CucumberOptions;
import cucumber.api.junit.Cucumber;

@RunWith(Cucumber.class)
@CucumberOptions(
    features = "src/test/resources/FeatureFiles/ReqresUser.feature",
    glue = {"com.stepdef"},
    monochrome = true,
    dryRun = false,
    tags = {"@API"},
    plugin = {"json:target/Jsonreports/api.json", "pretty"}
)
public class ApiTestRunner {
}
