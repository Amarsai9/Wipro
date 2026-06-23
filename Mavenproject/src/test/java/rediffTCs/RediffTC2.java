package rediffTCs;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
 
import rediffPage1.RediffHomePage;
import rediffPage1.RediffLoginPage;
import rediffPage1.RediffLoginPagePF;
import testNG.Baseclass;
 
public class RediffTC2 extends Baseclass{
	//WebDriver driver;
	RediffHomePage rhp;
	RediffLoginPagePF rlpf;
	@BeforeMethod
	public void setUp()
	{
		invokeBrowser("chrome");		
	}
	@Test
	public void rediffTC1() throws InterruptedException
	{
		driver.get("https://mail.rediff.com/cgi-bin/login.cgi");
		rlpf = new RediffLoginPagePF(driver);//calling the home page class
		rlpf.userName().sendKeys("admin");
		rlpf.password().sendKeys("admin123");
		Thread.sleep(2000);
		rlpf.rediffHome().click();//link-> Home page
		//How to perform actions on home page
		rhp = new RediffHomePage(driver);
		rhp.news().click();//click the new link
		Thread.sleep(2000);
	}

 
	
	@AfterMethod
	public void tearDown() throws InterruptedException
	{
		closeBrowser();
	}
}