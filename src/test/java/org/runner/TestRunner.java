package org.runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features="src/test/resources/Features/LoginFeature.feature",glue={"org.step","org.hooks"},monochrome=true,plugin= {"pretty"},dryRun=true)
public class TestRunner extends AbstractTestNGCucumberTests{

}
