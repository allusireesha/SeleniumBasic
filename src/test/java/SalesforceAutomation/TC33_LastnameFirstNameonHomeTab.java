package SalesforceAutomation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TC33_LastnameFirstNameonHomeTab {
	static WebDriver driver;
	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		loginpage();
		homeTab();
	}
	private static void homeTab() {
		WebElement Home=driver.findElement(By.className("brandPrimaryFgr"));
		Home.click();
		System.out.println("Home page displayed with first and last name");
		
		WebElement UserNamelink=driver.findElement(By.className("currentStatusUserName"));
		if(UserNamelink.isDisplayed()) {
			System.out.println("username link is displayed on left side "  +UserNamelink.getText());
		}else
		{
			System.out.println("Link not displayed");
		}
		
		
		String Expectedlink=UserNamelink.getText();
		
		WebElement myprofile=driver.findElement(By.id("userNavLabel"));
		String profilename=myprofile.getText();
		
		if(Expectedlink.equalsIgnoreCase(profilename)) {
			System.out.println("profile name and user name are same ");
		}else {
			System.out.println("profile name and username are not matched");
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
