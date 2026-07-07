package TestRunner;


import org.testng.annotations.DataProvider;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;


//@RunWith(Cucumber.class)

@CucumberOptions(
		features="src/test/java",
		glue="StepDefination",
		monochrome=true,
		dryRun=false,
		tags="@RegisterPage",
		plugin= {
				"pretty",
				"html:target/cucumber-reports.html"
		}
		
		
		)

public class RunnerTest extends AbstractTestNGCucumberTests{

	@Override
	@DataProvider(parallel=true)
	public Object[][] scenarios(){
		return super.scenarios();
	}
	
}
