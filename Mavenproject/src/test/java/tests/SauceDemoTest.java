package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import sauceDemoTest.LoginPage;
import sauceDemoTest.ProductPage;
import testNG.Baseclass;
public class SauceDemoTest extends Baseclass {
   @Test
   public void loginAndOpenProduct() throws InterruptedException {
	   
       invokeBrowser("chrome");
       driver.get("https://www.saucedemo.com");
       LoginPage lp = new LoginPage(driver);
       lp.enterUsername("standard_user");
       lp.enterPassword("secret_sauce");
       Thread.sleep(2000);
       lp.clickLogin();
       Thread.sleep(2000);
       Assert.assertTrue(driver.getCurrentUrl().contains("inventory"));
       ProductPage pp = new ProductPage(driver);
       Thread.sleep(2000);
       pp.clickBackpack();
       Thread.sleep(2000);
       System.out.println("Product opened successfully");
       driver.quit();
   }
}
