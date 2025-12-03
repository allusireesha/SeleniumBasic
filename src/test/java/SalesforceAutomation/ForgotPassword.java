package SalesforceAutomation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class ForgotPassword {
	
public static void main(String[] args) {
	//launch the browser
			WebDriverManager.chromedriver().setup();
			//WebDriverManager.edgedriver().setup();
			
			WebDriver driver = new ChromeDriver();
			
			//WebDriver driver=new EdgeDriver();
			// entering url
			driver.get("https://login.salesforce.com");
			driver.manage().window().maximize();
	
			//WebElement forgotpword=driver.findElement(By.id("forgot_password_link"));
			//forgotpword.click();
			WebElement username=driver.findElement(By.id("username"));
			username.sendKeys("1234 ");
			WebElement password=driver.findElement(By.id("password"));
			password.sendKeys("23123");
							
			
			
			WebElement login=driver.findElement(By.id("Login"));
			login.click();  
			
}
}
