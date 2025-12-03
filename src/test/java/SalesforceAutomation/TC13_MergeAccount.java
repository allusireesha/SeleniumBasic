package SalesforceAutomation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TC13_MergeAccount {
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
		
		WebElement Mergeaccount=driver.findElement(By.xpath("//a[text()='Merge Accounts']"));
		Mergeaccount.click();
		
		WebElement SearchAccount=driver.findElement(By.id("srch"));
		SearchAccount.sendKeys("Golden Tassels");
		
		WebElement FindAccount=driver.findElement(By.xpath("//input[@value='Find Accounts']"));
		FindAccount.click();
		
		WebElement cbox1=driver.findElement(By.id("cid0"));
		if(!cbox1.isSelected())
		cbox1.click();
		
		WebElement cbox2=driver.findElement(By.id("cid1"));
		if(!cbox2.isSelected())
		cbox2.click();
		
		
		WebElement next=driver.findElement(By.xpath("(//input[@name='goNext'])[1]"));
		next.click();
		
		WebElement merge=driver.findElement(By.xpath("(//input[@value=' Merge '])[1]"));
		merge.click();
		driver.switchTo().alert().accept();
		
		System.out.println("Accounts Merged");
		
		driver.quit();
		
		
		
		
		
		
		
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


