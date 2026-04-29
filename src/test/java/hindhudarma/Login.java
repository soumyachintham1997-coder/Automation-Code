package hindhudarma;

import org.testng.annotations.Test;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;

public class Login {
	WebDriver driver;
    WebDriverWait wait;
  @Test
  public void setup() throws InterruptedException {
	  ChromeOptions options = new ChromeOptions();
      options.addArguments("--incognito");

      driver = new ChromeDriver(options);
      driver.manage().window().maximize();
      driver.get("https://backend.hdcbhaktiapp.org/login");
         Thread.sleep(3000);
      wait = new WebDriverWait(driver, Duration.ofSeconds(10));
  }
  @Test(priority = 1)
  public void loginTest() {

      wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("signinSrEmail")))
              .sendKeys("msksharma108@gmail.com");

      driver.findElement(By.id("password")).sendKeys("1234");
      driver.findElement(By.xpath("//button[normalize-space()='Sign in']")).click();
  }
		  
  @Test(priority = 3, enabled = false)
	  public void addBlogs() throws InterruptedException {
		  wait.until(ExpectedConditions.elementToBeClickable(
	                By.xpath("//span[normalize-space()='Blogs']"))).click();
		  Thread.sleep(2000);
		  wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[normalize-space()='Add']"))).click();
		  Thread.sleep(2000);
          // =========TeluguTitle ========
		  wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("telugu_title")))
          .sendKeys("శుభ ముహూర్తాలు");
		  Thread.sleep(2000);
		  //==========English Title==========//
		  wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("english_title")))
          .sendKeys("Subhamuhurthalu");
		  Thread.sleep(2000);
		  // ======Short Description=======//
		  wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("telugu_short_description")))
          .sendKeys("ఈరోజు ముహూర్తాలుఈరోజు ముహూర్తాలుఈరోజు ముహూర్తాలుఈరోజు ముహూర్తాలు");
		  Thread.sleep(2000);
		  //============English Short Description English========//
		  wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("english_short_description")))
          .sendKeys("SubhamuhurthaluSubhamuhurthaluSubhamuhurthaluSubhamuhurthalu");
		  Thread.sleep(2000);
		  //=========ThumbnailImage======//
		  wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("thumbnail_image")))
          .sendKeys("C:\\Users\\ADMIN\\Downloads\\blog1.jpg");
		  Thread.sleep(2000);
		  //=======TelugyuContent==========//
		  wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//div[@class='note-editable'][1])")))
          .sendKeys("ఈరోజు ముహూర్తాలుఈరోజు ముహూర్తాలుఈరోజు ముహూర్తాలుఈరోజు ముహూర్తాలు");
		  Thread.sleep(2000);
		  //=================English Content============//
		  wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class='note-editable']")))
          .sendKeys("SubhamuhurthaluSubhamuhurthaluSubhamuhurthaluSubhamuhurthalu");
		  Thread.sleep(3000);
		  //=============Submit button=======//
		  wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[normalize-space()='Save']")))
          .click();
		  Thread.sleep(2000);
	  }
	  @Test(priority=2)
	  public void EditBlogs() throws InterruptedException {
		  //=================Blogsclick==============//
		  wait.until(ExpectedConditions.elementToBeClickable(
	                By.xpath("//span[normalize-space()='Blogs']"))).click();
		    wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[@class='edit btn text-dark btn-sm']"))).click();
		    Thread.sleep(2000);
		    // =========TeluguTitle ========
			  wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("telugu_title")))
	          .sendKeys("శుభ ముహూర్తాలులులు");
			  Thread.sleep(2000);
			  //==========English Title==========//
			  wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("english_title")))
	          .sendKeys("Subhamuhurthaluuuu");
			  Thread.sleep(2000);
			  // ======TeluguShort Description=======//
			  wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("telugu_short_description")))
	          .sendKeys("ఈరోజు ముహూర్తాలుఈరోజు ముహూర్తాలుఈరోజు ముహూర్తాలుఈరోజు ముహూర్తాలుముహూర్తాలు");
			  Thread.sleep(2000);
			  //============English Short Description English========//
			  wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("english_short_description")))
	          .sendKeys("SubhamuhurthaluSubhamuhurthaluSubhamuhurthalu");
			//=============Submit button=======//
			  wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[@type='submit']")))
	          .click();
			  Thread.sleep(2000);
		    
	  }
	  
  @AfterClass
  public void afterClass() {
  }

}
