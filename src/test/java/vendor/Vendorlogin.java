package vendor;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Vendorlogin {

    WebDriver driver;

    @BeforeClass
    public void beforeClass() throws InterruptedException {

    	ChromeOptions options = new ChromeOptions();
        options.addArguments("--disable-notifications");

        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        
        driver.get("https://dev.goodtograb.com/g2g-staging/vendor/login");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        wait.until(
             ExpectedConditions.visibilityOfElementLocated(By.id("exampleInputEmail"))).sendKeys("vendor11@yopmail.com");
        Thread.sleep(3000);
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("exampleInputPassword"))).sendKeys("Test@1234");
        Thread.sleep(3000);
        //Terms and Condition checkbox
        wait.until(ExpectedConditions.elementToBeClickable(By.id("terms_n_conditions"))).click();
        
        wait.until(ExpectedConditions.elementToBeClickable(By.id("loginVendor"))).click();

    }

    @Test
    public void test() {

        System.out.println("Login Test Executed");

    }
}