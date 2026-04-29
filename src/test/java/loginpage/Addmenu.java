package loginpage;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import pageobject.loginPage;

public class Addmenu {
	public static void main(String args[]) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		// 1. Create an instance of ChromeOptions
        ChromeOptions options = new ChromeOptions();
  Thread.sleep(3000);
        // 2. Add argument to disable notification pop-ups
        options.addArguments("--disable-notifications");
		driver.get("https://dev.goodtograb.com/g2g-staging/vendor/login");
		 
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
		// Initialize the Page Object by passing the driver
		loginPage loginPage = new loginPage(driver);
		loginPage.username().sendKeys("vendor11@yopmail.com"); 
				loginPage.password().sendKeys("Test@1234"); 
				loginPage.TermsandConditions().click();
				loginPage.Loginclick();
		
		}

}
