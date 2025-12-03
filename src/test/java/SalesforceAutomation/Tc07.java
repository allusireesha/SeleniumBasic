package SalesforceAutomation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Tc07 {
	static WebDriver driver;
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		loginpage();
		usermenu();
		
		
	}

	private static void usermenu() {
		
		WebElement userm=driver.findElement(By.id("userNav"));
		userm.click();
		
		WebElement mysettings=driver.findElement(By.xpath("//a[text()='My Settings']"));
		mysettings.click();
		
		WebElement personallink=driver.findElement(By.id("PersonalInfo_font"));
		personallink.click();
		
		WebElement loginhistory=driver.findElement(By.id("LoginHistory_font"));
		loginhistory.click();
		
		WebElement Downloadlink=driver.findElement(By.xpath("//a[contains(text(),'Download login history ')]"));
		Downloadlink.click();
		
		WebElement Displayandlayout=driver.findElement(By.id("DisplayAndLayout_font"));
		Displayandlayout.click();
		
		WebElement MyTab=driver.findElement(By.id("CustomizeTabs_font"));
		MyTab.click();
		
		WebElement Appdropdown=driver.findElement(By.id("p4"));
		Select dropdown=new Select(Appdropdown);
		dropdown.selectByVisibleText("Salesforce Chatter");
		
		WebElement AvailableTabs=driver.findElement(By.id("duel_select_0"));
		Select Tabs=new Select(AvailableTabs);
		Tabs.selectByVisibleText("Reports");
		
		WebElement add=driver.findElement(By.id("duel_select_0_right"));
		add.click();
		 boolean reportsAdded = driver.getPageSource().contains("Reports");

	        if (reportsAdded)
	            System.out.println("Reports tab added successfully");
	        else
	            System.out.println(" Reports tab NOT added");
		
	        //Email
	        
	        WebElement Email=driver.findElement(By.id("EmailSetup_font"));
	        Email.click();
	        
	        WebElement EmailSetting=driver.findElement(By.id("EmailSettings_font"));
	        EmailSetting.click();
	        
	        WebElement EmailName=driver.findElement(By.id("sender_name"));
	        EmailName.isDisplayed();
	        
	        WebElement EmailAddress=driver.findElement(By.id("sender_email"));
	        EmailAddress.isDisplayed();
	        
	        WebElement YesRadioButton=driver.findElement(By.id("auto_bcc1"));
	        YesRadioButton.click();
	        
	        WebElement save=driver.findElement(By.name("save"));
	        save.click();
	        
	        //calender
	        WebElement calender=driver.findElement(By.id("CalendarAndReminders_font"));
	        calender.click();
	        
	        WebElement ActivityReminder=driver.findElement(By.id("Reminders_font"));
	        ActivityReminder.click();
	        
	        WebElement openTestReminders=driver.findElement(By.id("testbtn"));
	        openTestReminders.click();
	        
	        System.out.println("pop up window displayed");
	        
	        
		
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
			Thread.sleep(20000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

}
