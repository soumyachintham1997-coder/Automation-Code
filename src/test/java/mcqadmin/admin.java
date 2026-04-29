package mcqadmin;

import org.testng.annotations.Test;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.Select;

import java.time.Duration;

public class admin {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeClass
    public void setup() throws InterruptedException {

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--incognito");

        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.get("https://dev2.mirakitech.com/mcq/login");
           Thread.sleep(3000);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Test(priority = 1,enabled=true,description="login")
    public void loginTest() throws InterruptedException {

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("signinSrEmail")))
                .sendKeys("admin@email.com");

        driver.findElement(By.name("password")).sendKeys("Admin@123");
        driver.findElement(By.xpath("//button[@type='submit']")).click();
        Thread.sleep(3000);
    }

    @Test(priority = 2,enabled = true,description="AddSubject")
    public void addSubject() throws InterruptedException {
        Thread.sleep(3000);
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//i[@class='bi bi-book-half nav-icon']"))).click();
           Thread.sleep(2000);
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[normalize-space()='Add New']"))).click();
        Thread.sleep(2000);
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("subjectName")))
                .sendKeys("Cadriology");
        Thread.sleep(2000);
        driver.findElement(By.xpath("//button[normalize-space()='Save Subject']")).click();
    }

   @Test(priority = 3,enabled = true,description="addLearningModule")
    public void addLearningModule() throws InterruptedException {
     // Menu Learning Module Menu Click
    	Thread.sleep(3000);
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//*[@id=\"navbarVerticalMenu\"]/div[3]/a/span"))).click();
        Thread.sleep(3000);
          // Add New Learning Module 
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[normalize-space()='Add New']"))).click();
        Thread.sleep(3000);
        Select subject = new Select(wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.xpath("(//select[@name='subject_id'])[1]"))));
        subject.selectByVisibleText("Brainnnnnnnnnnnnn");
        Thread.sleep(3000);
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//input[@class='form-control'])[2]")))
                .sendKeys("Anesticiaaaaa");
        Thread.sleep(3000);
        Select paid = new Select(wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("is_paid"))));
        paid.selectByVisibleText("Free");
        Thread.sleep(3000);
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[normalize-space()='Save Learning Module']"))).click();
    }

    @Test(priority = 4,enabled = true,description="Add MockTest")
   // Add MockTest
    public void addMockTest() throws InterruptedException {
    
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//span[normalize-space()='Mock Tests']"))).click();
        Thread.sleep(3000);
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[normalize-space()='Add New']"))).click();
        Thread.sleep(3000);
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("title")))
                .sendKeys("Techhh");

        Thread.sleep(3000);
        		WebElement dropdown = driver.findElement(By.xpath("//select[@class='form-control']"));
        		Select s = new Select(dropdown);
        		s.selectByVisibleText("Paid");
        		Thread.sleep(3000);
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//div[@data-placeholder='Type your message...']")))
                .sendKeys("Test Description");
        Thread.sleep(2000);
        Select status = new Select(wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.xpath("(//select[@class='form-control'])[4]"))));
        status.selectByVisibleText("Not Published");
        Thread.sleep(3000);
        Select durationType = new Select(wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.xpath("//select[@id='duration_type']"))));
        durationType.selectByVisibleText("Exam Wise");
        Thread.sleep(3000);
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("duration")))
                .sendKeys("5");
        Thread.sleep(3000);
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("pass_value")))
                .sendKeys("100");
        Thread.sleep(3000);
        wait.until(ExpectedConditions.elementToBeClickable(By.id("SubmitBtn"))).click();
    }

    @Test(priority = 5,enabled = true,description="// Assign Quetion to mocktest")
    // Assign Quetion to mocktest
    public void assignQuestion() throws InterruptedException {
         
    	//  MockTest Menu button
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("(//span[@class='nav-link-title'])[4]"))).click();
        Thread.sleep(3000);
     
        //Search 
       wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@id='datatableSearchInput']"))).sendKeys("Technooooo");
     
        Thread.sleep(3000);
        //Assign QuetionButton
        Thread.sleep(3000);
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[@class='btn btn-sm btn-soft-info']"))).click();
        Thread.sleep(3000);
        // Subject 
        Select subject = new Select(wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.xpath("//select[@id='subject_id-0']"))));
        subject.selectByVisibleText("Testt");
        Thread.sleep(3000);
          //Difficulty Level
        Select difficulty = new Select(wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.xpath("//select[@name='difficulty']"))));
        difficulty.selectByVisibleText("Easy");
        Thread.sleep(3000);
     // Question
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//div[@class='ql-editor ql-blank']")))
                .sendKeys("What is Anesthesia");
        Thread.sleep(3000);
       //Explanation 
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//*[@id=\"explanation-0\"]/div[1]")))
                .sendKeys("Test Explanation");
        Thread.sleep(3000);
         //Question Type
        Select type = new Select(wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"types-0\"]"))));
        type.selectByVisibleText("Single Answer");
        Thread.sleep(3000);
        // Total Options 
          Select options = new Select(wait.until(
                  ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"total_options-0\"]"))));
          options.selectByValue("2");
        
       // Option 1
          wait.until(ExpectedConditions.visibilityOfElementLocated(
                  By.xpath("//input[@placeholder='Option 1']")))
              .sendKeys("Isoflurane");

          // Option 2
          wait.until(ExpectedConditions.visibilityOfElementLocated(
                  By.xpath("//input[@placeholder='Option 2']")))
              .sendKeys("Isoflurane2");
          Thread.sleep(2000);
          wait.until(ExpectedConditions.elementToBeClickable(
        		  By.xpath("//*[@id=\"optionsDiv-0\"]/div[2]/div[1]/input[2]"))).click();
          Thread.sleep(2000);
          // Save All Questions Button
          wait.until(ExpectedConditions.elementToBeClickable(
                  By.xpath("//button[contains(@class,'btn-success')]")))
              .click();

          Thread.sleep(2000);
    }
    @Test(priority = 6,enabled = true,description="SalesReport")
   
    public void SalesReport() throws InterruptedException {
    	 // Sales Report menu Click
    	wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[@id='reportsDropdown']"))).click();
    	 Thread.sleep(3000);
    	 //user Reports
     	wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//a[@class='dropdown-item '])[1]"))).click();
     	Thread.sleep(3000);
     // Sales Report menu Click
     	Thread.sleep(3000);
    	wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[@id='reportsDropdown']"))).click();
    	 Thread.sleep(3000);	
   	// TransactionReports
    	wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"navbarVerticalMenu\"]/div[6]/ul/li[2]/a"))).click();
     	Thread.sleep(3000);
     	
    }
         
    @Test(priority = 7,enabled = true,description="QuestionsFeedback")
      // QuetionFeedback
    public void QuetionFeedback() throws InterruptedException {
    	wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//span[@class='nav-link-title'])[6]"))).click();
     	Thread.sleep(3000);
    	
    }
    
    @Test(priority = 8,enabled = false, description="EditSubject")
    public void EditSubject () throws InterruptedException{ 
    	wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//span[normalize-space()='Subjects']"))).click();
    	Thread.sleep(3000);
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//*[@id=\"DataTables_Table_0\"]/tbody/tr[1]/td[4]/button"))).click();
         Thread.sleep(3000);
      WebElement title=
    		  wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("edit_subject_name")));
                title.clear();
                title.sendKeys("Cardio");
                Thread.sleep(3000);
        driver.findElement(By.xpath("//*[@id=\"editSubjectForm\"]/div/div[3]/button[2]")).click();
    	
    }
    @Test(priority = 2,enabled = false,description="EditLearningModule")
    public void EditLearningModule() throws InterruptedException {
    	
    	 // Learning Module Menu Click
    	Thread.sleep(3000);
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//*[@id=\"navbarVerticalMenu\"]/div[3]/a/span"))).click();
        Thread.sleep(3000);
          // Edit Learning Module button
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//*[@id=\"DataTables_Table_0\"]/tbody/tr[1]/td[5]/button"))).click();
       //Edit Subject 
       Select subject = new Select(wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.xpath("//select[@id='edit_subject_id']"))));
        subject.selectByVisibleText("Cardio");
        Thread.sleep(3000);
        //Edit Learning Module Name 
       WebElement title=
    		   wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("edit_learning_module_name")));
           title.clear();
           title.sendKeys("Anesticiaaa");
          Thread.sleep(3000);
          //Edit Status
        Select paid = new Select(wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.xpath("//select[@id='edit_is_paid']"))));
        paid.selectByVisibleText("Paid");
     // Update Learning Module Button
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//*[@id=\"editLearningModuleForm\"]/div/div[3]/button[2]"))).click();	
    }
    
          @Test(priority = 4,enabled = false, description="EditMockTest")
          public void EditMockTest () throws InterruptedException{ 
        	//  MockTest Menu button
              wait.until(ExpectedConditions.elementToBeClickable(
                      By.xpath("(//span[@class='nav-link-title'])[4]"))).click();
              Thread.sleep(3000);
             //
              wait.until(ExpectedConditions.elementToBeClickable(
                      By.xpath("(//span[@class='nav-link-title'])[4]"))).click();
              Thread.sleep(3000); 
              //Search 
   wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@id='datatableSearchInput']")))
      .sendKeys("Technooooo");
         Thread.sleep(3000); 
             //Edit MockTestButton
      wait.until(ExpectedConditions.elementToBeClickable(
                      By.xpath("(//a[normalize-space()='Edit'])[1]"))).click();
                    Thread.sleep(3000);
                    // Subject 
    WebElement title =
    wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"title\"]")));
                        title.clear();
                        title.sendKeys("Testing");
                        Thread.sleep(3000);     
        
	     
          
//	@AfterClass
  //  public void tearDown() {
      //  if (driver != null) {
        //    driver.quit();
   //     }
    }
}