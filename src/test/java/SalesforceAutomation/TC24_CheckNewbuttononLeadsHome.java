package SalesforceAutomation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TC24_CheckNewbuttononLeadsHome {
	static WebDriver driver;
	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		loginpage();
		LeadsTab();
	}
	private static void LeadsTab() {
		
		WebElement Leads=driver.findElement(By.xpath("//a[text()='Leads']"));
		Leads.click();
		
		WebElement New=driver.findElement(By.xpath("//input[@value=' New ']"));
		New.click();
		
		WebElement LastName=driver.findElement(By.id("name_lastlea2"));
		LastName.sendKeys("ABCD");
		
		WebElement Company=driver.findElement(By.id("lea3"));
		Company.sendKeys("ABCD");
		
		WebElement Save=driver.findElement(By.xpath("(//input[@value=' Save '])[1]"));
		Save.click();
		
		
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
