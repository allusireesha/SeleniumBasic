package SalesforceAutomation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TC12_EditView {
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
		
		WebElement Viewdropdown=driver.findElement(By.id("fcf"));
		Select view=new Select(Viewdropdown);
		view.selectByVisibleText("abc");
		
		WebElement Edit=driver.findElement(By.xpath("//a[text()='Edit']"));
		Edit.click();
		
		WebElement ViewName=driver.findElement(By.id("fname"));
		ViewName.clear();
		ViewName.sendKeys("New Selenium");
		Thread.sleep(2000);
		
		WebElement FilterField=driver.findElement(By.id("fcol1"));
		Select Field=new Select(FilterField);
		Field.selectByVisibleText("Account Name");
		
		WebElement Operator=driver.findElement(By.id("fop1"));
		Select operator=new Select(Operator);
		operator.selectByVisibleText("contains");
		
		WebElement Value=driver.findElement(By.id("fval1"));
		Value.sendKeys("a");
		
		WebElement AvaialbleFields=driver.findElement(By.id("colselector_select_0"));
		Select field=new Select(AvaialbleFields);
		field.selectByVisibleText("Last Activity");
		
		WebElement save=driver.findElement(By.name("save"));
		save.click();
		
		
		
		
		
		
		
		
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
