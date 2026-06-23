package testNG;
	 
	import java.time.Duration;
	 
	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.openqa.selenium.interactions.Actions;
	import org.openqa.selenium.support.ui.ExpectedConditions;
	import org.openqa.selenium.support.ui.WebDriverWait;
	 
	public class ToolTipDemo {
	 
		public static void main(String[] args) {
			// TODO Auto-generated method stub
	 
			 // Initialize WebDriver
	        WebDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	        driver.get("https://jqueryui.com/tooltip/");
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	        try {
	            // 1. Switch to the demo iframe where the elements reside
	            WebElement demoFrame = wait.until(ExpectedConditions.presenceOfElementLocated(
	                    By.className("demo-frame")));
	            driver.switchTo().frame(demoFrame);
	            // 2. Locate the element that triggers the tooltip (e.g., the Age input field)
	            WebElement ageInputBox = wait.until(ExpectedConditions.visibilityOfElementLocated(
	                    By.id("age")));
	            // 3. Initialize Actions class and hover over the target element
	            Actions actions = new Actions(driver);
	            actions.moveToElement(ageInputBox).perform(); // .perform() executes the action chain
	            // 4. Locate the dynamic tooltip element that appears in the DOM after hover
	            WebElement toolTipElement = wait.until(ExpectedConditions.visibilityOfElementLocated(
	                    By.className("ui-tooltip-content")));
	            // 5. Fetch and print the tooltip text
	            String toolTipText = toolTipElement.getText();
	            System.out.println("Captured Tooltip Text: " + toolTipText);
	            // Quick assertion check
	            if (toolTipText.equals("We ask for your age only for statistical purposes.")) {
	                System.out.println("Test Passed: Tooltip text matches perfectly!");
	            } else {
	                System.out.println("Test Failed: Text did not match.");
	            }
	        } catch (Exception e) {
	            e.printStackTrace();
	        } finally {
	           driver.quit();
	        }
		}
	 
	}

