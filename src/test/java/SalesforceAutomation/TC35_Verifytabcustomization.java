package SalesforceAutomation;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TC35_Verifytabcustomization {
	static WebDriver driver;
	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		loginpage();
		removetabfromCustomizationtab();
		loginpage();
		VerifyTabRemove();
	}
	
	private static void removetabfromCustomizationtab() throws InterruptedException {
		WebElement AllTab=driver.findElement(By.id("AllTab_Tab"));
		AllTab.click();
		System.out.println("All Tab Page Displayed");
		
		WebElement customizeTab=driver.findElement(By.name("customize"));
		customizeTab.click();
		
		WebElement SelectdTab=driver.findElement(By.id("duel_select_1"));
		Select select=new Select(SelectdTab);
		select.selectByVisibleText("Libraries");
		
		WebElement Remove=driver.findElement(By.className("leftArrowIcon"));
		Remove.click();
		
		WebElement AvailableTabs=driver.findElement(By.id("duel_select_0"));
		Select select1=new Select((WebElement) AvailableTabs);
		select1.selectByVisibleText("Libraries");
		
		WebElement save=driver.findElement(By.name("save"));
		save.click();
		System.out.println("All Tab Page Displayed");
		
		WebElement Usermenu=driver.findElement(By.id("userNavLabel"));
		Usermenu.click();
		WebElement Logout=driver.findElement(By.className("menuButtonMenuLink"));
		Logout.click();
		System.out.println("Salesforce loginpage displayed");
		Thread.sleep(2000);
		
	}
	private static void VerifyTabRemove() {
		System.out.println("Verifying removed tab is NOT visible");

		 boolean isPresent = driver.findElements(By.xpath("//a[text()='Libraries']")).size() > 0;
        
        if (!isPresent) {
            System.out.println(" Removed tab is NOT displayed.");
        } else {
            System.out.println(" Tab is STILL displayed.");
        }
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
