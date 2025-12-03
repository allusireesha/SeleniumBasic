package SalesforceAutomation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TC23_TodaysLead {
	static WebDriver driver;
	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		loginpage();
		LeadsTab();
	}
	private static void LeadsTab() {
		// TODO Auto-generated method stub
		WebElement Leads=driver.findElement(By.xpath("//a[text()='Leads']"));
		Leads.click();
		
		WebElement View=driver.findElement(By.id("fcf"));
		Select view=new Select(View);
		view.selectByVisibleText("Today's Leads");
		
		WebElement Go=driver.findElement(By.className("btn"));
		Go.click();
	}
	private static void loginpage() throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
		driver=new ChromeDriver();
		driver.get("https://orgfarm-9ceae230c4-dev-ed.develop.my.salesforce.com/secur/frontdoor.jsp?sid=0Dg5000000BxkA!AQEAQNdtPFk8AVmKj.Aac4YEYurywOM5bRYN52QOF69uaAJpb6AEKlCJVf3uZBOAdmA6_.FLLWNQsRjkVxqk5GI7puoOH3dQ");
		
		//driver.manage().window().maximize();
		
	/*	WebElement username=driver.findElement(By.id("username"));
		username.sendKeys("allu.siree214@agentforce.com ");
		
		WebElement password=driver.findElement(By.id("password"));
		password.sendKeys("Salesforce19");
		
		WebElement login=driver.findElement(By.id("Login"));
		login.click();  
		Thread.sleep(20000);
		
		WebElement verify=driver.findElement(By.id("save"));
		verify.click();
		Thread.sleep(20000);
	}*/

}
}
