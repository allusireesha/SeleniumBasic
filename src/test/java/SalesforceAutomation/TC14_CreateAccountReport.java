package SalesforceAutomation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TC14_CreateAccountReport {
	static WebDriver driver;
	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		loginpage();
		createAccountreport();
			}
	
		
		private static void createAccountreport() throws InterruptedException {
		
		WebElement accountstab=driver.findElement(By.xpath("//a[text()='Accounts']"));
		accountstab.click();
		
		WebElement Reportlink=driver.findElement(By.xpath("//a[contains(text(),'Accounts with last activity > 30 days')]"));
		Reportlink.click();
		System.out.println("unsaved reports page is displayed");
		
		WebElement DateFieldDropDown=driver.findElement(By.id("ext-gen20"));//id("x-form-field-wrap x-form-field-trigger-wrap x-box-item")  ext-comp-1042
		DateFieldDropDown.click();
		Thread.sleep(1000);
		 
		//Select createdate=new Select(DateFieldDropDown);
		//createdate.selectByVisibleText("Created Date");
		WebElement Createdate=driver.findElement(By.xpath("//div[contains(text(),'Created Date')]"));
		Createdate.click();
		 Thread.sleep(1000);
		
		WebElement FromDate=driver.findElement(By.xpath("//img[@id='ext-gen153']"));
		//FromDate.click();
		 Thread.sleep(1000);
		//WebElement Today=driver.findElement(By.id("ext-gen153"));
		FromDate.sendKeys("11/24/2025");
		//Today.click();
		 Thread.sleep(1000);
		
		WebElement ToDate=driver.findElement(By.id("ext-comp-1045"));
		//ToDate.click();
		 //Thread.sleep(1000);
		//WebElement today=driver.findElement(By.className(" x-btn-text"));
		ToDate.sendKeys("11/24/2025");
		//today.click();
		 Thread.sleep(1000);
		WebElement Save=driver.findElement(By.id("ext-gen50"));
		Save.click();
		 Thread.sleep(1000);
		WebElement ReportName=driver.findElement(By.name("reportName"));
		ReportName.sendKeys("My Report");
		 Thread.sleep(1000);
		WebElement UName=driver.findElement(By.name("reportDevName"));
		UName.clear();
		UName.sendKeys("My Report");
		 Thread.sleep(1000);
		
		WebElement SaveandRun=driver.findElement(By.id("ext-gen338"));
		SaveandRun.click();
		
		System.out.println("Report Page is displayed");
		
		
		
		
		
		
		
	}
	private static void loginpage() throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
		driver=new ChromeDriver();
		driver.get("https://login.salesforce.com");
		
		//driver.manage().window().maximize();
		
		WebElement username=driver.findElement(By.id("username"));
		username.sendKeys("allu.siree214@agentforce.com ");
		
		WebElement password=driver.findElement(By.id("password"));
		password.sendKeys("Salesforce19");
		
		WebElement login=driver.findElement(By.id("Login"));
		login.click();  
		Thread.sleep(20000);
		
		WebElement verify=driver.findElement(By.id("save"));
		verify.click();
		Thread.sleep(20000);
	}

}
