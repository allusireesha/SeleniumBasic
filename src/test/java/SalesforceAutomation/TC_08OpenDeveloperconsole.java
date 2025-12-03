package SalesforceAutomation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TC_08OpenDeveloperconsole {
	static WebDriver driver;
	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		loginpage();
		usermenu();
		developerconsole();

	}

	private static void developerconsole() throws InterruptedException {
		
		WebElement developerconsole=driver.findElement(By.xpath("//a[text()='Developer Console']"));
		developerconsole.click();
		Thread.sleep(3000);
		
		for(String withhandles: driver.getWindowHandles()) {
			driver.switchTo().window(withhandles);
		}
		String expectedtittle="Developer Console";
		if(driver.getTitle().equals(expectedtittle)) {
			System.out.println("Developer Console page is dispayed");
		}
		else
		{
			System.out.println("Developer console page is not displayed");
		}
	Thread.sleep(2000);
		driver.close();
		
	
		System.out.println("developer window is closed");
		
	}

	private static void usermenu() {
		WebElement userm=driver.findElement(By.id("userNav"));
		userm.click();
		
	}

	private static void loginpage() {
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
		
		try {
			Thread.sleep(20000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		WebElement verify=driver.findElement(By.id("save"));
		
		verify.click();
		try {
			Thread.sleep(30000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
