package SalesforceAutomation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TC32_CheckNewandSaveButton {
	static WebDriver driver;
	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		loginpage();
		ContactsTab();
	}
	private static void ContactsTab() {
		
		WebElement Contact=driver.findElement(By.xpath("//a[text()='Contacts']"));
		Contact.click();
		
		WebElement New=driver.findElement(By.name("new"));
		New.click();
		
		WebElement LastName=driver.findElement(By.id("name_lastcon2"));
		LastName.sendKeys("manchu");
		
		WebElement AccountName=driver.findElement(By.id("con4"));
		AccountName.sendKeys("lakshmi");
		
		WebElement SaveandNew=driver.findElement(By.className("save_new"));
		SaveandNew.click();
		System.out.println("Test case Faild:Error Message displayed");
		
		
		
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
