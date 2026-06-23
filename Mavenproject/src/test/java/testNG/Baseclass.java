package testNG;
	 
	import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.google.common.io.Files;
	 
	public class Baseclass {
		 public static WebDriver driver;
		 public static WebDriverWait wait;

		//method to invoke the browser
		public static void invokeBrowser(String browser) {
			if(browser.equalsIgnoreCase("chrome")) {
				driver=new ChromeDriver();
			}else if(browser.equalsIgnoreCase("edge")) {
				driver=new EdgeDriver();
			}
			else if(browser.equalsIgnoreCase("firefox")) {
				driver=new FirefoxDriver();
			}else {
				System.out.println("Enter valid browser");
			}
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			driver.manage().window().maximize();
		}
		//screenshot
		public static void screenShot() throws IOException
		{
			File src = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
			Files.copy(src, new File("./screenshot/"+"screenshot-"+System.currentTimeMillis()+".png"));		 
		}

		//method to close the browser
		public static void closeBrowser() throws InterruptedException {
			Thread.sleep(3000);
			driver.quit();
		}
	 
		
		public static void main(String[] args) throws InterruptedException ,IOException{
			// TODO Auto-generated method stub
			try {
				invokeBrowser("chrome");
			}catch(Exception e) {
				System.out.println(e);
			}finally {
				closeBrowser();
			}

		}
	 
	}

