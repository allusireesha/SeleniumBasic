package Com.training.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class automationwithmethods {
	static WebDriver driver;
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		loginpage();
		hometab();
		//calc();
		//fileupload();
		//switchtotab();
		//windowalert();
		// promptalert();
		interactionstab();
		//doubleclick();
		tooltip();
		 
		
	}
	private static void tooltip() {
		WebElement tooltip=driver.findElement(By.xpath("//a[text()='Tool Tip']"));
		tooltip.click();
		
		WebElement right=driver.findElement(By.xpath("//div[contains(text(),'Right')]"));
		Actions action=new Actions(driver);
		action.moveToElement(right).build().perform();
		
		WebElement righttooltip=driver.findElement(By.xpath("//span[@class='tooltiptextr']"));
		String rtooltip=righttooltip.getText();
		System.out.println(rtooltip);
		
		String expectedtooltip="Rightbk";
		if(expectedtooltip.equalsIgnoreCase(rtooltip)) {
			System.out.println("tooltip matched");
		}else {
			System.out.println("tool tip mismatch");
		}
		
	}
	private static void doubleclick() {
		WebElement doubleclick=driver.findElement(By.xpath("//a[text()='Double Click']"));
		doubleclick.click();
		
		WebElement buttondclick=driver.findElement(By.xpath("//button[contains(text(),'Double Click')]"));
		Actions act=new Actions(driver);
		act.doubleClick(buttondclick).build().perform();
		
		
	}
	private static void interactionstab() {
		WebElement interaction=driver.findElement(By.xpath("//button[contains(text(),'Intractions')]"));
		Actions action=new Actions(driver);
		action.moveToElement(interaction).build().perform();
		
		
	}
	private static void promptalert() {
		WebElement alert=driver.findElement(By.xpath("//a[text()='Alert']"));
		alert.click();
		WebElement promptalert=driver.findElement(By.xpath("//button[contains(text(),'Promt Alert')]"));
		promptalert.click();
		driver.switchTo().alert().sendKeys("sireesha");		
		//driver.switchTo().alert().accept();
		driver.switchTo().alert().dismiss();
		
		
	}
	private static void windowalert() {
		WebElement alert=driver.findElement(By.xpath("//a[text()='Alert']"));
		alert.click();
		WebElement windowalert=driver.findElement(By.xpath("//button[contains(text(),'Window')]"));
		windowalert.click();
		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		//to handle the popup window
		driver.switchTo().alert().accept();
		
	}
	private static void switchtotab() {
		WebElement switchto=driver.findElement(By.xpath("//button[contains(text(),'Switch ')]"));
		Actions act=new Actions(driver);
		act.moveToElement(switchto).build().perform();
		
	}
	//method for login to appication
	public static void loginpage() {
		//launch the browser
		WebDriverManager.chromedriver().setup();
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--incognito");
		
	 driver=new ChromeDriver(options);
	driver.get(" https://selenium-prd.firebaseapp.com");
	driver.manage().window().maximize();
	//user name
	WebElement email=driver.findElement(By.id("email_field"));
	email.sendKeys(" admin123@gmail.com");
	//password
	WebElement password=driver.findElement(By.id("password_field"));
	password.sendKeys("admin123");
	//click
	WebElement login=driver.findElement(By.xpath("//button[text()='Login to Account']"));
	login.click();
	}
	//method for home tab
	public static void hometab() {
		
WebElement home=driver.findElement(By.xpath("//a[text()='Home']"));
		
		try {
			Thread.sleep(3000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		home.click();
		
	}
	
	/*public static void calc() {
		WebElement calc=driver.findElement(By.xpath("//a[contains(text(),'Calc')]"));
		
		//mouse hover to caliculater
		Actions action=new Actions(driver);
		action.moveToElement(calc).build().perform();
		
				
	}*/
	//method for mouse hover to file upload
	public static void fileupload() {
		WebElement fileupload=driver.findElement(By.xpath("//a[text()='File Upload']"));
		Actions file=new Actions(driver);
		file.moveToElement(fileupload).build().perform();
		
		
	}
	
	
}
