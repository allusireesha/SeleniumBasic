package SalesforceAutomation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TC26_CreatenewviewinContact {
	static WebDriver driver;
	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		loginpage();
		ContactsTab();
	}
	private static void ContactsTab() throws InterruptedException {
		// TODO Auto-generated method stub
		WebElement Contact=driver.findElement(By.xpath("//a[text()='Contacts']"));
		Contact.click();
		
		WebElement CreateNewView=driver.findElement(By.xpath("//a[text()='Create New View']"));
		CreateNewView.click();
		
		WebElement ViewName=driver.findElement(By.id("fname"));
		ViewName.sendKeys("siri");
		
		WebElement UniqueName=driver.findElement(By.id("devname"));
		UniqueName.clear();
		Thread.sleep(2000);
		UniqueName.sendKeys("siri");
		
		WebElement save=driver.findElement(By.xpath("(//input[@title='Save'])[1]"));
		save.click();
		
		
		
		
		
		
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
