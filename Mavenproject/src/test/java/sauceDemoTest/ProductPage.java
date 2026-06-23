package sauceDemoTest;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
public class ProductPage {
   WebDriver driver;
   public ProductPage(WebDriver driver) {
       this.driver = driver;
   }
   By backpack = By.id("item_4_title_link");
   public void clickBackpack() {
       driver.findElement(backpack).click();
   }
}