package SalesforceAutomation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TC16_CreateNewOppurtunity {
	static WebDriver driver;
	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		loginpage();
		oppurtunityTab();
	}
	private static void oppurtunityTab() {
		
		WebElement oppurtunity=driver.findElement(By.xpath("//a[@title='Opportunities Tab']"));
		oppurtunity.click();
		
		WebElement New=driver.findElement(By.xpath("//input[@value=' New ']"));
		New.click();
		
		WebElement OppurtunityName=driver.findElement(By.id("opp3"));
		OppurtunityName.sendKeys("Test");
		
		WebElement AccountName=driver.findElement(By.id("opp4"));
		AccountName.sendKeys("abc");
		
		//WebElement AccountNamelookup=driver.findElement(By.className("lookupIcon"));
		
		WebElement CloseDate=driver.findElement(By.id("opp9"));
		CloseDate.sendKeys("11/17/2025");
		
		WebElement Stage=driver.findElement(By.id("opp11"));
		Select stage=new Select(Stage);
		stage.selectByIndex(3);
		
		WebElement Probability=driver.findElement(By.id("opp12"));
		Probability.clear();
		Probability.sendKeys("60");
		
		WebElement LeadSource=driver.findElement(By.id("opp6"));
		Select leadsource=new Select(LeadSource);
		leadsource.selectByVisibleText("Phone Inquiry");
		
		WebElement PrimaryCompainSource=driver.findElement(By.id("opp17"));
		PrimaryCompainSource.sendKeys("user");
		
		WebElement Save=driver.findElement(By.xpath("(//input[@title='Save'])[1]"));
		Save.click();
		
		System.out.println("New oppurtunity created");
	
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
