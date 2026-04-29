package goodtograb;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;

public class CreateMenu {
	 WebDriver driver;
	    WebDriverWait wait;  
   @BeforeClass
	    
 public void beforeClass() throws InterruptedException {
 
	  ChromeOptions options = new ChromeOptions();
      options.addArguments("--incognito");
      options.addArguments("--disable-notifications");

      driver = new ChromeDriver(options);
      driver.manage().window().maximize();
      driver.get("https://dev.goodtograb.com/g2g-staging/admin/menu/231");
  

     wait = new WebDriverWait(driver, Duration.ofSeconds(15)); 
  }
   @Test(priority=1,enabled=false,description="createmenu")
  public void login() throws InterruptedException {
	  //  ============  Login==========//
      wait.until(ExpectedConditions.visibilityOfElementLocated(
              By.name("email")))
              .sendKeys("Admin@goodtograb.com");
    Thread.sleep(2000);
      driver.findElement(By.id("exampleInputPassword"))
              .sendKeys("GTG2025");
      Thread.sleep(2000);
      driver.findElement(By.xpath("//button[@type='submit']"))
              .click();
      // Click All Vendors
      wait.until(ExpectedConditions.elementToBeClickable(
              By.xpath("//a[normalize-space()='All Vendors']")))
              .click();
      Thread.sleep(2000);
    wait.until(ExpectedConditions.elementToBeClickable(
              By.xpath("//a[normalize-space()='Vendor Menu']")))
              .click();
      Thread.sleep(2000);
                 //========Vendor menu botton==========//
      wait.until(ExpectedConditions.elementToBeClickable(
              By.xpath("//tbody/tr[1]/td[8]/a[1]")))
              .click();
    //=============Menu Settings tab click=========//
      Thread.sleep(2000);
      wait.until(ExpectedConditions.elementToBeClickable(
              By.xpath  ("//a[normalize-space()='Menu Settings']"))).click();
   }
   //=============Category======//
      @Test(priority=2,enabled=false,description="AddCategory")
      public void Category() throws InterruptedException {
      Thread.sleep(2000);
      wait.until(ExpectedConditions.elementToBeClickable(
    		   By.xpath("//div[@class='add-category-btn']"))).click();
      //======Category  Field=====//Thread.sleep(2000);
      
      wait.until(ExpectedConditions.visibilityOfElementLocated(
    		  By.id("categoryNameInput"))).sendKeys("Dinner");
      //=======click===//
      Thread.sleep(2000);
      wait.until(ExpectedConditions.elementToBeClickable(
              By.xpath("//button[@id='nextBtn']"))).click(); 
      
      //=============Menu Settings tab click=========//
     Thread.sleep(2000);
      wait.until(ExpectedConditions.elementToBeClickable(
          By.xpath  ("//a[normalize-space()='Menu Settings']"))).click();
      }
      @Test(priority=2,enabled=false,description="AddMenu")
      public void AddMenu() throws InterruptedException {
      //=========Add New Item=======//
      wait.until(ExpectedConditions.elementToBeClickable(
    		  By.xpath (" //a[normalize-space()='+ Add New Item']"))).click();
      //==============Add New Item Menu Item Form=====//
    		//==========Item Name *=======//  
      Thread.sleep(2000);
      wait.until(ExpectedConditions.visibilityOfElementLocated(
    		  By.id("itemName"))).sendKeys("Prawns Biryani");
      //===========Outlet Item Price *========//
      Thread.sleep(2000);
      wait.until(ExpectedConditions.visibilityOfElementLocated(
    		  By.id("price"))).sendKeys("200");
      //==============Discounted Price*========//
      Thread.sleep(2000);
      wait.until(ExpectedConditions.visibilityOfElementLocated(
    		  By.id("finalPrice"))).sendKeys("100");
      //==========Food Type *========//
      Thread.sleep(2000);
   // Locate dropdown
      WebElement foodTypeDropdown = driver.findElement(By.id("foodType"));

      // Create Select object
      Select foodType = new Select(foodTypeDropdown);

      // Select option
      foodType.selectByVisibleText("Non-Veg");
      //=============Volume (in gms)*======//
      wait.until(ExpectedConditions.visibilityOfElementLocated(
    		  By.id("volume"))).sendKeys("500");
      
   // Click Pickup Start Time field
      Thread.sleep(2000);
      WebElement pickupStartTime = wait.until(
  	        ExpectedConditions.visibilityOfElementLocated(By.id("pickupStartTime")));

  	((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", pickupStartTime);

  	pickupStartTime.sendKeys("12:46:PM");
    //=============Pick Up endtime)*======//
  	Thread.sleep(2000);
  	WebElement pickupEndtime= wait.until(
  	        ExpectedConditions.visibilityOfElementLocated(By.id("pickupEndTime")));

  	((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", pickupEndtime);
  	pickupEndtime.sendKeys("8:46:PM");
      //==========Item Photo===========//
      Thread.sleep(3000);
      wait.until(ExpectedConditions.visibilityOfElementLocated(
    		  By.id("itemPhoto"))).sendKeys("C:\\Users\\ADMIN\\Downloads\\Biryani.jpg");  
      
     
    //=========add Item Submit Button===//    
    	Thread.sleep(2000);
    	wait.until(ExpectedConditions.elementToBeClickable(
                By.id("saveItemBtn"))).click();   
      //=========Today Surplus Tab=======/
      wait.until(ExpectedConditions.elementToBeClickable(
    		  By.xpath("//a[contains(text(),'Today’s Surplus')]"))).click();
     
      //==========today surplus Tab edit button ===========//
            Thread.sleep(2000);
    	wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//i[@class='fas fa-pencil-alt']"))).click();
    	//=====Update Prawns Biryani pop up//
    	//=====Quantity Filed=======//
    	wait.until(ExpectedConditions.visibilityOfElementLocated(
    			By.id("modal-quantity"))).clear();
    	 wait.until(ExpectedConditions.visibilityOfElementLocated(
       		  By.id("modal-quantity"))).sendKeys("50");
    	
            // Click Pickup Start Time field
    	     
    	      wait.until(ExpectedConditions.visibilityOfElementLocated(
    	    			By.xpath("//input[@id='modal-pickup-start']"))).clear();
    	      Thread.sleep(2000);
    	      WebElement pickupStartTime1 = wait.until(
    	  	        ExpectedConditions.visibilityOfElementLocated(By.id("modal-pickup-start")));

    	  	((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", pickupStartTime1);

    	    	pickupStartTime1.sendKeys("2:46:PM");
    	    	
    	    	// Click Pickup End Time field
      	      Thread.sleep(2000);
      	    wait.until(ExpectedConditions.visibilityOfElementLocated(
	    			By.xpath("//input[@id='modal-pickup-end']"))).clear();
      	      WebElement pickupEndTime = wait.until(
      	  	        ExpectedConditions.visibilityOfElementLocated(By.id("modal-pickup-end")));

      	  	((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", pickupEndTime);

      	    	pickupEndTime.sendKeys("7:46:PM");
    	 //===========save Button===========//
    	 Thread.sleep(2000);
    	 wait.until(ExpectedConditions.visibilityOfElementLocated(
          		  By.xpath("//button[normalize-space()='Save']"))).click();  
      }
      // Menu Detailed screen
    	 @Test(priority=2,enabled=false,description="Menu Detailed Screen")
         public void MenuDetailedScreen() throws InterruptedException {
    //=================menu settings Click=================//
     Thread.sleep(2000);
      wait.until(ExpectedConditions.elementToBeClickable(
     		  By.xpath("//a[normalize-space()='Menu Settings']"))).click();
      Thread.sleep(2000);
      //==================Menu detail Click===============//
      wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@class='item-name']"))).click();
      Thread.sleep(2000);
      //==============item Name===============//
      wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("itemName"))).sendKeys("Prawns Biryaniiiiii");
      Thread.sleep(2000);
      //===========Outlet Item Price *=============//
      wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("price"))).sendKeys("600");
      Thread.sleep(2000);
      //===============Discounted Price*===========//
      wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("finalPrice"))).sendKeys("300");
      Thread.sleep(2000);
      //===============Volume (in gms)*=============//
      wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("volume"))).sendKeys("1000");
      Thread.sleep(2000);
    	 //==============Update Button=========//
      wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("saveItemBtn"))).click();
    	 
    	
  }

  @AfterClass
  public void afterClass() {
  }

}
