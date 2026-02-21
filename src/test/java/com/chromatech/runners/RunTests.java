package com.chromatech.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
    plugin = "html:target/cucumber-reports/chromatech-reports.html", //report will be generated automatically after tests
    features = "src/test/resources/features", //path to files
    glue = "com.chromatech.stepDefinitions", //classpath to java classes
    tags = "@Smoke, @DataDrivenTesting", 
    dryRun = false
)

public class RunTests extends AbstractTestNGCucumberTests {
    
}
