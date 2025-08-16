package runner;


//import org.junit.runner.RunWith;
//import io.cucumber.junit.Cucumber;
//import io.cucumber.junit.CucumberOptions;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
//@RunWith(Cucumber.class)

@CucumberOptions(

	    features = {".\\src\\test\\resources\\Features\\rahulshetty.feature"},      // Path to feature files

	    glue = {"stepDefinitions"},              // Package for step definitions and hooks
//	    		tags="@smoke",
	    		plugin = {

	    		        "pretty",
	    		        "html:target/cucumber-report.html",
	    		        "runner.CucumberExtentReportPlugin"
	    		       	    		    },

	    		 monochrome = false

	)

	public class TestRunner extends AbstractTestNGCucumberTests {

	    // Empty class - the annotations drive the configuration

}
 
