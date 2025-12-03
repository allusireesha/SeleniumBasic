package Com.training.selenium;



import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class seleniumwindow {
	static WebDriver driver;
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		loginpage();
		home();
		Switchto();
		windows();
	}

	private static void windows() {
		// TODO Auto-generated method stub
		WebElement Window=driver.findElement(By.xpath("//a[text()='Windows']"));
		Window.click();
		
		
		WebElement newwindow= driver.findElement(By.xpath("//button[contains(text(),'Window')]"));
		newwindow.click();
		
		String parentwindow=driver.getWindowHandle();
		System.out.println(parentwindow);
		
		/*HashSet<String> windows=(HashSet<String>) driver.getWindowHandles();
		
		for(String window:windows) {
			System.out.println(window);
		}*/
		
		for(String window:driver.getWindowHandles()) {
			driver.switchTo().window(window);
		}
		
		System.out.println(driver.getTitle());
		
		
		//driver.findElement(By.id("APjFqb")).sendKeys("selenium"); it wont  work
	}

	private static void Switchto() {
		WebElement switchto=driver.findElement(By.xpath("//button[contains(text(),'Switch ')]"));
		Actions act=new Actions(driver);
		act.moveToElement(switchto).build().perform();
		
	}

	private static void home() {
		// TODO Auto-generated method stub
WebElement home=driver.findElement(By.xpath("//a[text()='Home']"));
		
		try {
			Thread.sleep(3000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		home.click();
		
	}

	private static void loginpage() {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--incognito");
		
	 driver=new ChromeDriver(options);
	driver.get(" https://selenium-prd.firebaseapp.com");
	//driver.manage().window().maximize();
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

}
