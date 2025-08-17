package testrunners;

import org.testng.annotations.DataProvider;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions
(features = "C:\\Users\\HOME\\eclipse-workspace\\MySeleniumProject\\Features", 
glue = {"cucumberProject" }, 
tags = "@Total", 
plugin = { "json:target/cucumber-reports/CucumberTestReport.json",
	"pretty", "html:target/cucumber-reports/cucumber-pretty.html", 
	"rerun:target/cucumber-reports/rerun.txt",

	"usage:target/cucumber-reports/usage.json",
	//"io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm",
	"com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"})

public class ParallelExecution extends AbstractTestNGCucumberTests{
	@Override
	@DataProvider(parallel = true)
	public Object[][] scenarios() {
		return super.scenarios();
	}
}
