package SalesforceAutomation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TC10_Accountpage {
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
		
		WebElement newbutton=driver.findElement(By.name("new"));
		newbutton.click();
		
		WebElement accountname=driver.findElement(By.id("acc2"));
		accountname.sendKeys("myaccount");
		Thread.sleep(2000);
		
		WebElement type=driver.findElement(By.id("acc6"));
		Select select=new Select(type);
		select.selectByValue("Technology Partner");
		Thread.sleep(2000);
		
		WebElement customerpriority=driver.findElement(By.id("00Ng5000000HQm6"));
		Select priority=new Select(customerpriority);
		priority.selectByValue("High");
		Thread.sleep(2000);
		
		WebElement save=driver.findElement(By.name("save"));
		save.click();
		
		
		
		
	}
	private static void loginpage() {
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
		
		try {
			Thread.sleep(20000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		WebElement verify=driver.findElement(By.id("save"));
		
		verify.click();
		try {
			Thread.sleep(10000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
