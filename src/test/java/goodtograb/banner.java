package goodtograb;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeTest;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterTest;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
public class banner {
	WebDriver driver;
	WebDriverWait Wait;
  @Test(priority=2,enabled=false,description="addBanner")
  public void addBanner() throws InterruptedException {

	  Wait.until(ExpectedConditions.elementToBeClickable(
		        By.xpath("//span[contains(text(),'Home')]"))).click();

		Wait.until(ExpectedConditions.elementToBeClickable(
		        By.xpath("//a[normalize-space()='Banners']"))).click();

		Wait.until(ExpectedConditions.elementToBeClickable(
		        By.xpath("//a[normalize-space()='Add Home Banner']"))).click();

		// Locate Restaurant dropdown
		WebElement dropdown = Wait.until(
		        ExpectedConditions.visibilityOfElementLocated(
		                By.xpath("//select[@placeholder='Select Restaurant']")));
		  Thread.sleep(2000);

		// Create Select object
		Select select = new Select(dropdown);

		// Select option
		select.selectByVisibleText("vendor");

		// Locate Media Type dropdown
		WebElement mediaTypeDropdown = Wait.until(
		        ExpectedConditions.elementToBeClickable(
		                By.xpath("//select[@name='media_type']")));

		// Create Select object
		Select mediaType = new Select(mediaTypeDropdown);
         Thread.sleep(2000);
		// Select option
		mediaType.selectByVisibleText("Image");

		// Upload Banner Image
		Thread.sleep(2000);
		Wait.until(ExpectedConditions.visibilityOfElementLocated(
		       By.id("imageUpload"))).sendKeys("C:\\Users\\ADMIN\\Downloads\\good_to_grab_holi_banner_520x3608174.png");

		// Click Create Banner button
		Wait.until(ExpectedConditions.elementToBeClickable(
		        By.xpath("//button[normalize-space()='Create Banner']")))
		        .click(); 
  }
		@Test(priority=3,enabled=false,description="EditBanner")
		public void EditBanner() throws InterruptedException {
		
	/*	//======================Edit Banner================/
		@Test(priority=1,enabled=true,description="EditBanner")
		// Click the edit/view icon
		Wait.until(ExpectedConditions.elementToBeClickable(
		        By.xpath("//*[@id='basic-datatable']//tbody//tr[1]//td[6]//a//i")))
		    .click();  */
		// Wait for the dropdown to be visible
		WebElement dropdown1 = Wait.until(ExpectedConditions.visibilityOfElementLocated(
		        By.xpath("//select[@placeholder='Select Restaurant']")));

		// Create Select object
		Select select1 = new Select(dropdown1);

		// Select option by visible text
		select1.selectByVisibleText("Natukodi");
		Thread.sleep(2000);
		// Upload Banner Image
				Thread.sleep(2000);
				Wait.until(ExpectedConditions.visibilityOfElementLocated(
				       By.id("imageUpload"))).sendKeys("C:\\Users\\ADMIN\\Downloads\\good_to_grab_holi_banner_520x3608174.png");
		//===========update Button===========//
		Wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@type='submit']"))).click();

		
	}
  @BeforeTest
  @Test(priority=1,enabled=false,description="EditBanner")
  public void beforeTest() throws InterruptedException {
	  ChromeOptions options = new ChromeOptions();
      options.addArguments("--disable-notifications");

      driver = new ChromeDriver(options);
      driver.manage().window().maximize();
      
      driver.get("https://dev.goodtograb.com/g2g-staging/admin/menu/231");
      Wait = new WebDriverWait(driver, Duration.ofSeconds(15));
      Wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("email")))
      .sendKeys("Admin@goodtograb.com");

driver.findElement(By.id("exampleInputPassword"))
      .sendKeys("GTG2025");

driver.findElement(By.xpath("//button[@type='submit']")).click();
Thread.sleep(2000);
      
      
  }
  @AfterTest
  public void afterTest() {
  }

}
