package SalesforceAutomation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TC30_ChechErrorMessage {
	static WebDriver driver;
	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		loginpage();
		ContactsTab();
	}
	private static void ContactsTab() {
		
		WebElement Contact=driver.findElement(By.xpath("//a[text()='Contacts']"));
		Contact.click();
		
		WebElement CreateNewView=driver.findElement(By.xpath("//a[text()='Create New View']"));
		CreateNewView.click();
		
		
		WebElement UniqueName=driver.findElement(By.id("devname"));
		UniqueName.sendKeys("zzz");
		
		WebElement save=driver.findElement(By.xpath("(//input[@title='Save'])[1]"));
		save.click();
		
		WebElement ErrorMessage=driver.findElement(By.id("errorMsg"));
		
		
		if(ErrorMessage.getText().contains(" Error: You must enter a value")){
			System.out.println("Error message Displayed ");
		}else {
			System.out.println("Error message Displayed not displayed");
		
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
