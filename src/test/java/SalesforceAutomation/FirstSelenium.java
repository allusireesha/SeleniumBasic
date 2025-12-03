package SalesforceAutomation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.firefox.FirefoxDriver;
//import org.openqa.selenium.edge.EdgeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class FirstSelenium {
	
	public static void main(String[] args)  {
		
		//launch the browser
		WebDriverManager.chromedriver().setup();
		//WebDriverManager.edgedriver().setup();
		
		WebDriver driver = new ChromeDriver();
		
		//WebDriver driver=new EdgeDriver();
		// entering url
		driver.get("https://login.salesforce.com");
		driver.manage().window().maximize();
		
		//enter user name 
		
		WebElement username=driver.findElement(By.id("username"));
		username.sendKeys("allu.siree214@agentforce.com ");
		//enter password
		WebElement password=driver.findElement(By.id("password"));
		password.sendKeys("Salesforce19");
		
		
		//WebElement rememberme=driver.findElement(By.id("rememberUn"));
		//rememberme.click();
		
		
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
			Thread.sleep(20000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		WebElement setup=driver.findElement(By.id("setupLink"));
		setup.click();
		
		
		
		
		//driver.findElement(By.xpath("//a[text()='Logout']")).click();
	
		//driver.findElement(By.id("forgot_password_link")).click();
	}

}
