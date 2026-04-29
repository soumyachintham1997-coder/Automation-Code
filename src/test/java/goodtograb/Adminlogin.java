package goodtograb;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.AfterClass;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Adminlogin {
    WebDriver driver;
    WebDriverWait wait;

    @BeforeClass
    @Test
    public void beforeClass() {
        // Initialize driver
        driver = new ChromeDriver();

        // Maximize window
        driver.manage().window().maximize();

        // Initialize wait
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Open URL
        driver.get("https://dev.goodtograb.com/g2g-staging/admin/menu/231");

        // Enter email
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@type='email']")))
                .sendKeys("Admin@goodtograb.com");

        // Enter password
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("exampleInputPassword")))
                .sendKeys("GTG2025");

        // Click submit
        wait.until(ExpectedConditions.elementToBeClickable(By.id("submit"))).click();
    }

    @AfterClass
    public void afterClass() {
        if (driver != null) {
            driver.quit();
        }
    }
}
