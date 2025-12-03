package Com.training.selenium;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class AutoComplete {
	static WebDriver driver;
	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		loginpage();
		hometab();
	}
	private static void hometab() throws InterruptedException {
		// TODO Auto-generated method stub
		WebElement home=driver.findElement(By.xpath("//a[text()='Home']"));
		Thread.sleep(3000);
		home.click();
		WidgetTab();
	}
	private static void WidgetTab() {
		// TODO Auto-generated method stub
		WebElement widget=driver.findElement(By.xpath("//button[contains(text(),'Widget')]"));
		Actions action=new Actions(driver);
		action.moveToElement(widget).build().perform();
		
		WebElement autocomplete=driver.findElement(By.xpath("//a[text()='AutoComplete']"));
		autocomplete.click();
		WebElement input=driver.findElement(By.id("myInput"));
		input.sendKeys("In");
	
		List<WebElement> countries=driver.findElements(By.id("myInputautocomplete-list"));
		for(WebElement country:countries) {
			System.out.println(country.getText());
			if(country.getText().equalsIgnoreCase("India")) {
				country.click();
			}
		}
		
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
