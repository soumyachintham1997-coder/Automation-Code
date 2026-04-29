package vendor;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class VendorAddMenu {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeTest
    public void setup() {

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--disable-notifications");

        driver = new ChromeDriver(options);
        driver.manage().window().maximize();

        wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        driver.get("https://dev.goodtograb.com/g2g-staging/vendor/login");

        // Email
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("exampleInputEmail")))
                .sendKeys("vendor11@yopmail.com");

        // Password
        driver.findElement(By.id("exampleInputPassword"))
                .sendKeys("Test@1234");

        // Terms checkbox
        wait.until(ExpectedConditions.elementToBeClickable(By.id("terms_n_conditions"))).click();

        // Login button
        wait.until(ExpectedConditions.elementToBeClickable(By.id("loginVendor"))).click();
    }

    @Test(priority = 1)
    public void vendorMenu() throws InterruptedException {

        // Click Menu
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='Menu']"))).click();
            Thread.sleep(3000);
        // Click Menu Settings
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[text()='Menu Settings']"))).click();
    //============Create Menu================//
        // Select Category
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//*[@id=\"menu-settings-section\"]/div[2]/div[1]/div[2]/a"))).click();

        // Item Name
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("itemName")))
                .sendKeys("Mutton Biryani");

        // Price
        driver.findElement(By.id("price")).sendKeys("400");

        // Final Price
        driver.findElement(By.id("finalPrice")).sendKeys("200");

        // Food Type Dropdown
        WebElement dropdown = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("foodType")));
        Select select = new Select(dropdown);
        select.selectByVisibleText("Non-Veg");

        // Volume
        driver.findElement(By.id("volume")).sendKeys("500");

        // Pickup Start Time
        driver.findElement(By.id("pickupStartTime")).sendKeys("11:30 AM");

        // Pickup End Time
        driver.findElement(By.id("pickupEndTime")).sendKeys("10:30 PM");

        // Upload Image (Make sure file exists)
        WebElement upload = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.id("itemPhoto")));
        upload.sendKeys("C:\\Users\\ADMIN\\Downloads\\natukodi2.avif");

        // Save Item
        wait.until(ExpectedConditions.elementToBeClickable(By.id("saveItemBtn"))).click();
    }

 /*  @AfterTest
    public void tearDown() {
        if (driver != null) {
            driver.quit();              */
        
    
}