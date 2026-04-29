package goodtograb;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.annotations.*;

public class createvendor {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeTest
    public void setup() {

        ChromeOptions options = new ChromeOptions();
        //options.addArguments("--incognito");
        options.addArguments("--disable-notifications");

        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.get("https://dev.goodtograb.com/g2g-staging/admin/vendor-additional-info/252");
    

       wait = new WebDriverWait(driver, Duration.ofSeconds(15));

      // Login
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//input[@type='email']")))
                .sendKeys("Admin@goodtograb.com");

        driver.findElement(By.id("exampleInputPassword"))
                .sendKeys("GTG2025");

        driver.findElement(By.xpath("//button[@type='submit']"))
                .click();
   

     // Click All Vendors
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[normalize-space()='All Vendors']")))
                .click();

        // Click Create Vendors
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[normalize-space()='Create Vendors']")))
                .click();
    
    }
    @Test
    public void createVendor() throws InterruptedException {

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("first_name")))
                .sendKeys("Test");

        driver.findElement(By.name("last_name")).sendKeys("Vendor");
        driver.findElement(By.name("email")).sendKeys("vendor00@test.com");
        driver.findElement(By.name("phone")).sendKeys("9087654323");
        driver.findElement(By.name("password")).sendKeys("Test@123");
        driver.findElement(By.name("confirm_password")).sendKeys("Test@123");
        driver.findElement(By.name("restro_name")).sendKeys("Test Restaurant");
       //address
        WebElement address = wait.until(ExpectedConditions
                .visibilityOfElementLocated(By.name("address")));
          address.sendKeys("Hyderabad");
          Thread.sleep(2000);
          // small wait for suggestions
       address.sendKeys(Keys.ARROW_DOWN);
        address.sendKeys(Keys.ENTER);
        Thread.sleep(2000);
        driver.findElement(By.name("city")).sendKeys("Hyderabad");
        Thread.sleep(2000);
        driver.findElement(By.name("zip_code")).sendKeys("500001");
        Thread.sleep(2000);
     // Select Hour
     // Locate the time input field
        driver.findElement(By.xpath("//input[@id='open_timing']"))
              .sendKeys("09:30AM");

        Thread.sleep(3000);
        driver.findElement(By.name("close_timing"))
        .sendKeys("09:30PM");

         Thread.sleep(2000);
        driver.findElement(By.name("platform_charge")).sendKeys("5");
        driver.findElement(By.name("gst_number")).sendKeys("22AAAAA0000A1Z5");
        Thread.sleep(2000);
        driver.findElement(By.name("fssai")).sendKeys("12345678901234");
        Thread.sleep(2000);
        // Dropdowns
        Select restaurantType = new Select(driver.findElement(By.name("restaurant_type")));
        restaurantType.selectByIndex(1);
        Thread.sleep(2000);

        Select foodType = new Select(driver.findElement(By.name("restaurant_food_type_id")));
        foodType.selectByIndex(1);
         Thread.sleep(2000);
        // File Upload (Give full file path including file name)
        driver.findElement(By.name("profile_image"))
                .sendKeys("C:\\Users\\ADMIN\\Downloads");
        Thread.sleep(2000);

        driver.findElement(By.name("cover_image"))
                .sendKeys("C:\\Users\\ADMIN\\Downloads");
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        // Click Save
        driver.findElement(By.xpath("(//button[@class='btn btn-outline-success'])[1]")).click();
    }  
   
      /*  @Test
        public void fillBankDetails() throws InterruptedException {

            // Bank Name
            driver.findElement(By.name("bank_name"))
                    .sendKeys("SBI");

            // Account Number
            driver.findElement(By.name("account_number"))
                    .sendKeys("33969878763");

            // Account Holder Name
            driver.findElement(By.name("account_holder_name"))
                    .sendKeys("John Doe");

            // IFSC Code
            driver.findElement(By.name("ifsc_code"))
                    .sendKeys("SBIN001234");

            // Account Type
            driver.findElement(By.name("account_type"))
                    .sendKeys("Savings");

            // Branch Name
            driver.findElement(By.name("Enter Branch Name"))
                    .sendKeys("Hyderabad");
Thread.sleep(500);
            // Click Save
            driver.findElement(By.xpath("//button[@type='submit']")).click();
        }*/
         
          
          
          
        
        
        
        
    @AfterTest
    public void tearDown() {
        
    }
}
    