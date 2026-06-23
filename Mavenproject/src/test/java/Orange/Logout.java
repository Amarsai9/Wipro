package Orange;
 
import org.openqa.selenium.WebDriver;

import org.openqa.selenium.WebElement;

import org.openqa.selenium.support.FindBy;

import org.openqa.selenium.support.PageFactory;
 
public class Logout {

	WebDriver driver;

	public Logout(WebDriver driver) {

		this.driver=driver;

		PageFactory.initElements(driver, this);

	}


	@FindBy(xpath="//p[@class='oxd-userdropdown-name']") WebElement dropdown;

	@FindBy(linkText="Logout") WebElement logout;

	public WebElement dropdown() {

		return dropdown;

	}

	public WebElement logout() {

		return logout;

	}

}

 