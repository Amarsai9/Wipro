package Runner;
 
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;
 
@RunWith(Cucumber.class)
@CucumberOptions(
		features="src\\test\\java\\Cucumber\\Tester.feature",
		glue="StepDef", monochrome=true,
		plugin= {"pretty","html:Reports/Tester.html"}, tags="@Smoke"
		)
public class TesterRunner {
 
} 
