package Runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		features = "src/test/resources/features/jpetstore.feature",
    glue = {"StepDef", "hooks"},
    plugin = {"pretty", "html:target/report.html"},
    monochrome = true
)

public class JpetRunner extends AbstractTestNGCucumberTests {
}