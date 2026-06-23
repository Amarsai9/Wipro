
package Runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
    features = "src/test/resources/features",
    glue = {"StepDef", "hooks"},
    monochrome = true,
    tags = "@Smoke",
    plugin = {"pretty", "html:target/HRMSHooks.html"}
)
public class HRMSRunner extends AbstractTestNGCucumberTests {

}
