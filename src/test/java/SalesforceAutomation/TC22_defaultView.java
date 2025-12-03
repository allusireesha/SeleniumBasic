package SalesforceAutomation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TC22_defaultView {
	static WebDriver driver;
	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		loginpage();
		LeadsTab();
		logout();
		loginpage();
		LeadsTab();
		verifydefaultview();
	}
	private static void verifydefaultview() throws InterruptedException {
		Thread.sleep(1000);
		WebElement Go=driver.findElement(By.className("btn"));
		Go.click();
	}
	private static void logout() throws InterruptedException {
		Thread.sleep(1000);
		WebElement UserMenu=driver.findElement(By.className("menuButtonLabel"));
		UserMenu.click();
		
		WebElement logout=driver.findElement(By.xpath("//a[@title='Logout']"));
		logout.click();
	}
	private static void LeadsTab() throws InterruptedException {
		
		WebElement Leads=driver.findElement(By.xpath("//a[text()='Leads']"));
		Leads.click();
		
		WebElement View=driver.findElement(By.id("fcf"));
		Select view=new Select(View);
		view.selectByVisibleText("Today's Leads");
		Thread.sleep(1000);
		
		
		
		
		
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
