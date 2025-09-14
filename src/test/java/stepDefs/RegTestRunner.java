package stepDefs;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;


@CucumberOptions(
		features ="C:\\Users\\mdhra\\eclipse-workspace\\com.agileCucumber\\src\\test\\resources\\featureFiles",
		glue ={"stepDefs","hooks"},
		tags ="@smoke",
		plugin = {"pretty","html:target/cucumberReport.html","json:target/report.json"}
		
		
		)

public class RegTestRunner extends AbstractTestNGCucumberTests{

}
