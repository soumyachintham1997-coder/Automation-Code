package goodtograb;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;

public class orderhistory {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeClass
    public void beforeClass() {

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--disable-notifications");

        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.get("https://dev.goodtograb.com/g2g-staging/admin/menu/231");

        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    @Test
    public void f() throws InterruptedException {

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("email")))
                .sendKeys("Admin@goodtograb.com");

        driver.findElement(By.id("exampleInputPassword"))
                .sendKeys("GTG2025");

        driver.findElement(By.xpath("//button[@type='submit']")).click();
    Thread.sleep(2000);
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//span[contains(text(),'Orders')]"))).click();
        Thread.sleep(2000);
        //============order=Button===========//
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[normalize-space()='Orders']"))).click();
   Thread.sleep(2000);
        WebElement dropdown = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//tbody/tr[1]/td[10]/select")));

        Select select = new Select(dropdown);
        select.selectByVisibleText("View");
      //=============confirm button click=======//
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[normalize-space()='Confirm']"))).click();
       //==========confirm pop up button==========//
        Thread.sleep(2000);
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[normalize-space()='Yes']"))).click();
        Thread.sleep(2000);
        wait.until(ExpectedConditions.elementToBeClickable(By.id("//tbody/tr[1]/td[6]/a[1]/i[1]"))).click();
        Thread.sleep(2000);                 
        //==============Cancel Button===========//
        Thread.sleep(2000);
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='Cancel']"))).click();
        Thread.sleep(2000);
        //===========Pop up No Button Click===========//
     //   wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@class='swal2-cancel swal2-styled']"))).click();
        Thread.sleep(2000);
       
        //==========pop up Yes Button click========//
        Thread.sleep(2000);
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='Yes']"))).click();
        //============cancel order Remark Popup=========//
        Thread.sleep(2000);
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@type='text']"))).sendKeys("Due to Low Stock");
        Thread.sleep(2000);
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@type='submit']"))).click();
    }

    @AfterClass
    public void afterClass() {
       // driver.quit();
    }
}