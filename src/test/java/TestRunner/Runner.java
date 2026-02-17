package TestRunner;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(features = "C:\\Bootcamp_SeleniumTesting2026\\Cucumber_BBD\\Features\\EndToEndTesting.feature",
glue= {"StepDefinition"},
plugin = {"pretty","html:test-output","json:json_output/cucumber.json","junit: junit_xml/cucumber.xml"},
monochrome = true)

public class Runner {
	
	
}
