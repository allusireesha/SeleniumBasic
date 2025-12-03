package SalesforceAutomation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TC4a_Testforgotpassword {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
		
		WebDriver driver;
		driver=new ChromeDriver();
		driver.get("https://login.salesforce.com");
		//driver.manage().window().maximize();
		
		WebElement ForgotPassword=driver.findElement(By.id("forgot_password_link"));
		ForgotPassword.click();
		
		WebElement EnterUserName=driver.findElement(By.id("un"));
		EnterUserName.sendKeys("allu.siree@gmail.com");
		
		WebElement Continue=driver.findElement(By.id("continue"));
		Continue.click();
		
		WebElement CheckyourEmail=driver.findElement(By.id("header"));
		String actualresult=CheckyourEmail.getText();
		String ExpResult="Check Your Email";
		
		if(actualresult.equalsIgnoreCase(ExpResult)) {
			System.out.println("password reset message page is displayed");
		}else {
			System.out.println("Testcase Failed");
		}
		
	}

}
