package runner;




import org.junit.jupiter.api.Test;
import org.junit.platform.suite.api.ConfigurationParameter;
import org.junit.platform.suite.api.IncludeEngines;
import org.junit.platform.suite.api.SelectClasspathResource;
import org.junit.platform.suite.api.Suite;


//import static io.cucumber.junit.platform.engine.Constants.PLUGIN_PROPERTY_NAME;
//import static io.cucumber.junit.platform.engine.Constants.GLUE_PROPERTY_NAME;
//@RunWith(Cucumber.class)
@Suite
@IncludeEngines("cucumber")
//@CucumberOptions(features="src/test/resources",glue= "stepDefinition")
@SelectClasspathResource("features")
//@ConfigurationParameter(key = GLUE_PROPERTY_NAME, value = "stepdefinitions")

//@ConfigurationParameter(key=PLUGIN_PROPERTY_NAME, value="pretty")
public class TestRunner {
	
	@Test	
	public void openBrowser(){
		System.out.println("Opening BRowser");
	}
	
	

}

