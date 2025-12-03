package SalesforceAutomation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TC37_Blockinganevencalenderwithweeklyrecurrance {
	static WebDriver driver;
	public static void main(String[] args) throws InterruptedException {
		loginpage();
		homeTab();
	}
	private static void homeTab() {
		WebElement Home=driver.findElement(By.className("brandPrimaryFgr"));
		Home.click();
		System.out.println("Home page displayed with first and last name");
		
		WebElement TodaysDate=driver.findElement(By.className("pageDescription"));
		String day=TodaysDate.getText();
		System.out.println("date displyed" +day);
		TodaysDate.click();
		
		WebElement CalenderLink=driver.findElement(By.className("pageType"));
		String calenderwithname=CalenderLink.getText();
		System.out.println("Calender for First name and last name page displyed" +calenderwithname);
		
		WebElement time=driver.findElement(By.id("p:f:j_id25:j_id61:20:j_id64"));
		time.click();
		System.out.println("New Event page is displayed");
		
		WebElement SubjectCombo=driver.findElement(By.className("comboboxIcon"));
		SubjectCombo.click();
		System.out.println("New PopUp ComboBox Opened");
		
		String mainWindow = driver.getWindowHandle();
        for (String winHandle : driver.getWindowHandles()) {
            driver.switchTo().window(winHandle);
        }
        WebElement other=driver.findElement(By.className("listItem4"));
        other.click();
        driver.switchTo().window(mainWindow);
        System.out.println("Popup Window Closed and other option displyed in subject field");
        
        WebElement EndTime=driver.findElement(By.id("EndDateTime_time"));
        EndTime.click();
		
        WebElement sevenpm=driver.findElement(By.id("timePickerItem_38"));
        sevenpm.click();
        
        WebElement Reoccurence=driver.findElement(By.id("IsRecurrence"));
        Reoccurence.click();
		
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
