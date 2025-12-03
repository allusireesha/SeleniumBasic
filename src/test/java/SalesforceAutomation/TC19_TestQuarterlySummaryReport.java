package SalesforceAutomation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TC19_TestQuarterlySummaryReport {
	static WebDriver driver;
	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		loginpage();
		oppurtunityTab();
	}
	private static void oppurtunityTab() {
		// TODO Auto-generated method stub
		WebElement oppurtunity=driver.findElement(By.xpath("//a[@title='Opportunities Tab']"));
		oppurtunity.click();
	
		WebElement Interval=driver.findElement(By.id("quarter_q"));
		Select interval=new Select(Interval);
		interval.selectByVisibleText("Next FQ");
		
		WebElement Include=driver.findElement(By.id("open"));
		Select include=new Select(Include);
		include.selectByVisibleText("Open Opportunities");
		
		WebElement RunReport=driver.findElement(By.xpath("//input[@title='Run Report']"));
		RunReport.click();
		
		System.out.println("Opportunity Report is displayed");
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
