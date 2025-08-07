package runner;
import org.junit.runner.RunWith;
import io.cucumber.junit.*;
 
@RunWith(Cucumber.class)
@CucumberOptions(
		features="src/test/resources/feature",
		glue ="stepDefinitions",
		plugin= {"pretty"},
		monochrome=true
		)
	
 
public class TestRunner {
	
 
}