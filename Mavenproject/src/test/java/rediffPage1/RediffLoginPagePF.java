package rediffPage1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
 
public class RediffLoginPagePF {
	
	WebDriver driver;
	
	public RediffLoginPagePF(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	/*
	 * //Identify the web-elements By rediffHome =
	 * By.xpath("//img[@alt='Rediff.com logo']"); By userName =
	 * By.xpath("//input[@name='login']"); By password = By.id("password"); //css ->
	 * input[name='passwd']
	 */	
	
	@FindBy(xpath="//img[@alt='Rediff.com logo']") WebElement home;
	@FindBy(name="login") WebElement userName;
	@FindBy(id="password") WebElement password;
	
	//User defined methods
	//driver.findElement(By.xpath("//input[@name='login']");
	public WebElement userName()
	{
		return userName;
	}
	
	public WebElement password()
	{
		return password;
	}
	
	public WebElement rediffHome()
	{
		return home;
	}
 
}