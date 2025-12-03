package SalesforceAutomation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TC34_Verifyeditedlastnameupdatedvariousplaces {
	static WebDriver driver;
	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		loginpage();
		homeTab();
	}

	private static void homeTab() throws InterruptedException {
		WebElement Home=driver.findElement(By.className("brandPrimaryFgr"));
		Home.click();
		System.out.println("Home page displayed with first and last name");
		
		WebElement UserNamelink=driver.findElement(By.className("currentStatusUserName"));
		UserNamelink.click();
		
		WebElement editprofile=driver.findElement(By.xpath("//a[@class='contactInfoLaunch editLink']"));
		editprofile.click();
	Thread.sleep(3000);
	System.out.println("Edit profile popup id dispayed with contact tab selection");
	
	WebElement iframe=driver.findElement(By.id("contactInfoContentId"));
	driver.switchTo().frame(iframe);
	
	
	WebElement about=driver.findElement(By.xpath("//a[contains(text(),'About')]" ));
	about.click();
	System.out.println("last name ,first name and nick name displayed");
	
	WebElement Lastname=driver.findElement(By.id("lastName"));
	Lastname.clear();
	Lastname.sendKeys("A");
	
	WebElement saveall=driver.findElement(By.xpath("//input[@value='Save All']"));
	saveall.click();
	Thread.sleep(3000);
	driver.switchTo().defaultContent();
	System.out.println("edit profile page closed");
	
	String updatedNameLeft = driver.findElement(By.id("tailBreadcrumbNode")).getText();
    System.out.println("Updated name on profile header: " + updatedNameLeft);

    String updatedNameTop = driver.findElement(By.id("userNavLabel")).getText();
    System.out.println("Updated name in top-right menu: " + updatedNameTop);

    Thread.sleep(2000);
    driver.quit();
		
		
		
	}

	private static void loginpage() throws InterruptedException {
		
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
