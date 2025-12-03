package SalesforceAutomation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TC36_Blockinganeventinthecalender {
	static WebDriver driver;
	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		loginpage();
		homeTab();
	}

	private static void homeTab() throws InterruptedException {
		// TODO Auto-generated method stub
		WebElement Home=driver.findElement(By.className("brandPrimaryFgr"));
		Home.click();
		System.out.println("Home page displayed with first and last name");
		
		WebElement TodaysDate=driver.findElement(By.xpath("//span[@class='pageDescription']/a"));
		String day=TodaysDate.getText();
		System.out.println("date displyed" +day);
		TodaysDate.click();
		
		WebElement CalenderHeader=driver.findElement(By.className("pageType"));
		String calenderwithname=CalenderHeader.getText();
		System.out.println("Calender for First name and last name page displyed" +calenderwithname);
		Thread.sleep(2000);
		
		WebElement time=driver.findElement(By.xpath("//a[contains(text(),' 8:00 PM')]"));
		time.click();
		Thread.sleep(1000);
		System.out.println("New Event page is displayed");
		
		WebElement SubjectCombo=driver.findElement(By.className("comboboxIcon"));
		SubjectCombo.click();
		Thread.sleep(2000);
		System.out.println("New PopUp ComboBox Opened");
		
		
		
		String mainWindow = driver.getWindowHandle();
        for (String winHandle : driver.getWindowHandles()) {
        	if (!winHandle.equals(mainWindow)) {
            driver.switchTo().window(winHandle);
        }
       }
        
        WebElement other=driver.findElement(By.xpath("//a[text()='Other']"));
        other.click();
        Thread.sleep(2000);
        driver.switchTo().window(mainWindow);
        Thread.sleep(2000);
        System.out.println("Popup Window Closed and other option displyed in subject field");
        
        WebElement EndTime=driver.findElement(By.id("EndDateTime_time"));
        EndTime.click();
        Thread.sleep(2000);
        WebElement ninepm=driver.findElement(By.id("timePickerItem_42"));
        ninepm.click();
        Thread.sleep(2000);
        WebElement save=driver.findElement(By.name("save"));
        save.click();
        
        WebElement link=driver.findElement(By.id("p:f:j_id25:j_id69:28:j_id71:0:j_id72:calendarEvent:j_id84)"));
        link.getText();
        
        System.out.println("The 'Calendar for FirstName LastName' page should be displayed with 'Other' event in the time slot 8:00PM to 9:00PM, as a link." +  link.getText());
        
        		
	}

	private static void loginpage() throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriverManager.chromedriver().setup();
		driver=new ChromeDriver();
		driver.get("https://login.salesforce.com");
		
		//driver.manage().window().maximize();
		
		WebElement username=driver.findElement(By.id("username"));
		username.sendKeys(" allusireesha19704@agentforce.com ");
		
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
