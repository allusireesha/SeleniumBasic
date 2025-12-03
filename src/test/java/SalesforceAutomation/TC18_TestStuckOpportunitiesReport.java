package SalesforceAutomation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TC18_TestStuckOpportunitiesReport {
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
		
		WebElement StuckOppurtunity=driver.findElement(By.xpath("//a[text()='Stuck Opportunities']"));
		StuckOppurtunity.click();
		
		System.out.println("Stuck Opportunities Page is Diaplyed");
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
