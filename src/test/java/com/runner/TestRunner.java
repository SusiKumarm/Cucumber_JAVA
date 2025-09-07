package com.runner;

import org.junit.runner.RunWith;
import org.testng.annotations.Test;

import cucumber.api.CucumberOptions;
import cucumber.api.SnippetType;
import cucumber.api.junit.Cucumber;




@RunWith(Cucumber.class)
@CucumberOptions(features="src\\test\\resources\\FeatureFiles\\FacebookPage.feature",
	glue="com.stepdef",
	monochrome=true,
	dryRun=false,
	
	tags= {"@Smoke"}, 
	snippets=SnippetType.CAMELCASE,
	plugin= {"json:target/Jsonreports/pass.json"})


public class TestRunner {

}
  