package StepDef;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import io.cucumber.java.en.*;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class JpetSteps {

    WebDriver driver;
    WebDriverWait wait;

    @Given("User is on JPetStore homepage")
    public void open_homepage() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://jpetstore.aspectran.com/");
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @When("User clicks on Sign In")
    public void click_signin() {
        WebElement signIn = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//a[@href='/account/signonForm']")
                )
        );
        signIn.click();
    }

    @When("User enters username {string} and password {string}")
    public void enter_credentials(String username, String password) {

        WebElement user = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.name("username"))
        );
        user.clear();
        user.sendKeys(username);

        WebElement pass = driver.findElement(By.name("password"));
        pass.clear();
        pass.sendKeys(password);

        WebElement loginBtn = driver.findElement(
                By.xpath("//input[@value='Login']")
        );
        loginBtn.click();
    }

    // ✅ NEW STEP - CLICK FISH
    @Then("User clicks on Fish")
    public void click_fish() {
        WebElement fish = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//a[@href='/categories/FISH']")
                )
        );
        fish.click();
    }

    // ✅ NEW STEP - LOGOUT
    @Then("User logs out")
    public void logout() {
        WebElement logout = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//a[contains(text(),'Sign Out')]")
                )
        );
        logout.click();
    }

    // ✅ CLOSE BROWSER
    @Then("User closes browser")
    public void close_browser() {
        driver.quit();
    }
}