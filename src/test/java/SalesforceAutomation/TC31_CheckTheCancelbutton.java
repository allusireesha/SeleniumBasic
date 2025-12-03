package SalesforceAutomation;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TC31_CheckTheCancelbutton {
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
		
		WebElement ViewName=driver.findElement(By.id("fname"));
		ViewName.sendKeys("eee");
		
		WebElement UniqueName=driver.findElement(By.id("devname"));
		UniqueName.sendKeys("www");
		
		WebElement Cancel=driver.findElement(By.name("cancel"));
		Cancel.click();
		
		WebElement Viewdropdown=driver.findElement(By.id("fcf"));
		Select select=new Select(Viewdropdown);
		List<WebElement> viewall=select.getOptions();
		
		boolean viewfound = false;
		for(WebElement view:viewall) {
			//System.out.println(view.getText());
			if(view.getText().equals("eee")) {
				viewfound= true;
				break;
			}
		}
			if(viewfound) {
				System.out.println("view created");
			}else
			{
				System.out.println("view not created");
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
