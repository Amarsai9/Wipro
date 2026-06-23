package StepDef;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import HRMPages.HRMLoginPage;
import Orange.Logout;
import hooks.HRMSHooks;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
 
public class HRMSStepDef{
	WebDriver driver=HRMSHooks.driver;
	WebDriverWait wait;
	HRMLoginPage loginPage;
	Logout lo;
	
	@Given("User is on HRMSLogin page")
	public void user_is_on_hrms_login_page() {
	    // Write code here that turns the phrase above into concrete actions
	    System.out.println("invoke the browser");
	    //Open the browser
	    wait =new WebDriverWait(driver,Duration.ofSeconds(10));
//	    driver = new ChromeDriver();
//	    wait=new WebDriverWait(driver,Duration.ofSeconds(10));
//	    driver.manage().window().maximize();
//	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//	    driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");	    
	}
 
	@When("User enters username as {string} and {string}")
	public void user_enters_username_as_and(String name, String password) throws InterruptedException {
	    // Write code here that turns the phrase above into concrete actions
	    //Identify the web-elements
		loginPage = new HRMLoginPage(driver);
		loginPage.userName(name);
		loginPage.password(password);
		loginPage.submit();
	}
 
	@Then("user login validation result for username {string} and password {string} is {string}")
	public void user_login_validation_result_for_username_and_password_is(String username, String password,String expectedResult) throws InterruptedException, IOException {
	    // Write code here that turns the phrase above into concrete actions
	    String expectedURL="dashboard";
	    lo=new Logout(driver);
	    boolean isLoggedIn;
	    
	    try {
	    	wait.until(ExpectedConditions.urlContains(expectedURL));
	    	isLoggedIn=true;
	    }catch(TimeoutException e) {
	    	isLoggedIn=false;
	    
	    }
	    
	    //validation
	 // validation
	    if(expectedResult.equalsIgnoreCase("pass") && isLoggedIn)
	    {
	        Assert.assertTrue(true);
	        System.out.println("Login success as expected");

	        lo.dropdown().click();
	        Thread.sleep(2000);
	        lo.logout().click();
	    }
	    else if(expectedResult.equalsIgnoreCase("fail") && !isLoggedIn)
	    {
	        Assert.assertTrue(true);
	        System.out.println("Login failed as expected");
	    }
	    else
	    {
	        Assert.fail("Expected: " + expectedResult + " but result mismatched");
	    }	
	    	
	    }
	}
 