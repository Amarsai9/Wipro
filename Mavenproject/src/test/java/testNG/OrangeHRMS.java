package testNG;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
 
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
 
import testNG.Baseclass;
 
public class OrangeHRMS extends Baseclass{
	Properties prop;
	@BeforeClass
	public void openBrowser() throws IOException {
		invokeBrowser("chrome");
		prop=new Properties();
		FileInputStream fis=new FileInputStream("data.properties");
		prop.load(fis);
		fis.close();
		wait=new WebDriverWait(driver,Duration.ofSeconds(15));
		
	}
	
	@Test(priority=1)
	public void login() throws InterruptedException {
		String URL=prop.getProperty("url");
		String Username=prop.getProperty("username");
		String Password=prop.getProperty("password");
		
		driver.navigate().to(URL);	
		WebElement usernameBox=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@name='username']")));
		usernameBox.clear();
		usernameBox.sendKeys(Username);
		
		WebElement passwordBox=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@name='password']")));
		passwordBox.clear();
		passwordBox.sendKeys(Password);
		
		WebElement loginButton=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[@type='submit']")));
		loginButton.click();
		WebElement page=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h6[text()='Dashboard']")));
			
	}
	
	@Test(priority=2, dependsOnMethods="login")
	public void logout() throws InterruptedException {
		WebElement profileIcon=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[@class='oxd-userdropdown-tab']")));
		profileIcon.click();
		
		WebElement logout=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[text()='Logout']")));
		logout.click();
		
		Thread.sleep(3000);
		
	
	}
	
	@AfterClass
	public void closebrowser() throws InterruptedException {
		 closeBrowser();
	}
	
	
	
		
}
