package Com.training.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class xpathexample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
		
		WebDriver driver= new ChromeDriver();
				
		driver.get("https://kohls.com");
		WebElement shopbycatagory=driver.findElement(By.xpath("//div[text()='shop by category']"));
		try {
			Thread.sleep(3000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		shopbycatagory.click();
		WebElement holidaygiftshop=driver.findElement(By.xpath("//a[text()='Holiday Gift Shop']"));
		holidaygiftshop.click();
	}

}
