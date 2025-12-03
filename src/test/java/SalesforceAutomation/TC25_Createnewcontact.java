package SalesforceAutomation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TC25_Createnewcontact {
	static WebDriver driver;
	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		loginpage();
		ContactsTab();
	}
	private static void ContactsTab() throws InterruptedException {
		WebElement Contact=driver.findElement(By.xpath("//a[text()='Contacts']"));
		Contact.click();
		Thread.sleep(2000);
		WebElement New=driver.findElement(By.name("new"));
		New.click();
		Thread.sleep(2000);
		WebElement LastName=driver.findElement(By.xpath("//input[@id='name_lastcon2']"));
		LastName.sendKeys("last");
		Thread.sleep(2000);
		
		
		WebElement AccountName=driver.findElement(By.id("con4"));
		AccountName.sendKeys("abc");
		Thread.sleep(2000);
		
		WebElement Save=driver.findElement(By.className("btn"));
		Save.click();
		Thread.sleep(2000);
		
		System.out.println("New contact  created");
		
		
	}
	private static void loginpage() throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
		driver=new ChromeDriver();
		driver.get("https://login.salesforce.com");
		
		//driver.manage().window().maximize();
		
		WebElement username=driver.findElement(By.id("username"));
		username.sendKeys("allu.siree214@agentforce.com");
		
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
