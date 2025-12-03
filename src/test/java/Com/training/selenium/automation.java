package Com.training.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;



public class automation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
			WebDriverManager.chromedriver().setup();
			//ChromeOptions options = new ChromeOptions();
			//options.addArguments("--incognito");
			
			WebDriver driver=new ChromeDriver();
		driver.get(" https://selenium-prd.firebaseapp.com");
		
		WebElement email=driver.findElement(By.id("email_field"));
		email.sendKeys(" admin123@gmail.com");
		
		WebElement password=driver.findElement(By.id("password_field"));
		password.sendKeys("admin123");
		
		WebElement login=driver.findElement(By.xpath("//button[text()='Login to Account']"));
		login.click();
		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		//handle the password popup alert
		driver.switchTo().alert().accept();
		
		WebElement home=driver.findElement(By.xpath("//a[text()='Home']"));
		
		try {
			Thread.sleep(3000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		home.click();
		
		
		
		driver.findElement(By.id("name")).sendKeys("Sireesha");
		driver.findElement(By.name("lastname")).sendKeys("allu");
		driver.findElement(By.id("postaladdress")).sendKeys("sdf,dsf");
		driver.findElement(By.id("personaladdress")).sendKeys("guntur");
		
		
		driver.findElement(By.xpath("//input[@value='female']")).click();
		driver.findElement(By.xpath("//input[@value='male']")).click();
		
		
		
		//find the dropdown element 
		WebElement citydropdown=driver.findElement(By.id("city"));
		//pass theelement to the selelct constructor-- select is a class to perform dropdown
		//pass the elememt to the select class object
		
		Select city= new Select(citydropdown);
		city.selectByVisibleText("MUMBAI");
		
		WebElement coursedropdown=driver.findElement(By.id("course"));
		Select course=new Select(coursedropdown);
		course.selectByIndex(1);
		
		WebElement districtdropdown=driver.findElement(By.id("district"));
		Select district=new Select(districtdropdown);
		district.selectByValue("goa");
		
		WebElement statedropdown=driver.findElement(By.id("state"));
		Select state=new Select(statedropdown);
		state.selectByIndex(3);
		
		driver.findElement(By.id("pincode")).sendKeys("45036");
		driver.findElement(By.id("emailid")).sendKeys("abc@gmail.com");
		//driver.findElement(By.xpath("//button[text()='Submit']")).click();
		
		}
		
		

		
		
		
		
		
		
		
		
		
		
		
		
	

}
