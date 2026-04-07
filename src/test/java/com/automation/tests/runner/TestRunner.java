package com.automation.tests.runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import io.cucumber.testng.FeatureWrapper;
import io.cucumber.testng.PickleWrapper;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

@CucumberOptions(features = "src/main/java/com/automation/features", glue = "com.automation.tests.stepDefinitions", tags = "@practice", monochrome = true, plugin = {
                "pretty",
                "html:target/cucumber-reports/cucumber-pretty.html",
                "json:target/cucumber-reports/CucumberTestReport.json"
})

// tags = '@smoke and not @wip'
// name = {"^Successful login.*"},

// publish = true //Cucumber offers a free cloud service to host your test
// reports. By setting this to true, your test results will automatically be
// uploaded to reports.cucumber.io, and it will print a unique link in your
// console that you can share with your team.

// snippets = CucumberOptions.SnippetType.CAMELCASE, When you have a step in
// your feature file that doesn't exist in your Java code, Cucumber suggests the
// code snippet for you. You can configure whether you want those suggestions
// formatted using Camel Case or Underscore.

public class TestRunner extends AbstractTestNGCucumberTests {

        // Gives Cucumber scenarios to TestNG one by one.
        @Override
        @DataProvider(parallel = false)
        public Object[][] scenarios() {
                return super.scenarios();
        }

        // Runs each Cucumber scenario as a TestNG test.
        @Override
        @Test(dataProvider = "scenarios")
        public void runScenario(PickleWrapper pickleWrapper, FeatureWrapper featureWrapper) {
                super.runScenario(pickleWrapper, featureWrapper);
        }
}
