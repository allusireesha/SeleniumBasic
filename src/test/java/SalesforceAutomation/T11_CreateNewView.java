package SalesforceAutomation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class T11_CreateNewView {
	static WebDriver driver;
	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		loginpage();
		AccountTab();
	}

	private static void AccountTab() throws InterruptedException {
		// TODO Auto-generated method stub
		WebElement accountstab=driver.findElement(By.xpath("//a[text()='Accounts']"));
		accountstab.click();
		Thread.sleep(2000);
		
		WebElement NewView=driver.findElement(By.xpath("//a[text()='Create New View']"));
		NewView.click();
		Thread.sleep(2000);
		
		WebElement ViewName=driver.findElement(By.id("fname"));
		ViewName.sendKeys("view123");
		Thread.sleep(2000);
		
		WebElement UniqueViewName=driver.findElement(By.id("devname"));
		UniqueViewName.clear();
		Thread.sleep(1000);
		
		UniqueViewName.sendKeys("view123");
		Thread.sleep(2000);
		
		WebElement save=driver.findElement(By.name("save"));
		save.click();
		Thread.sleep(2000);
		
		WebElement Viewdropdown=driver.findElement(By.name("fcf"));
		Select select=new Select(Viewdropdown);
		String newview=select.getFirstSelectedOption().getText();
		
		String Expectedview="view123";
		
		if(newview.equalsIgnoreCase(Expectedview)) {
			System.out.println("New View created");
		}else {
			System.out.println("View not created");
			
		}
		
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
