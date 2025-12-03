package Com.training.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DropDownExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriverManager.chromedriver().setup();
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.globalsqa.com/demo-site/draganddrop/");
		
		WebElement iframe=driver.findElement(By.xpath("(//iframe[@class='demo-frame'])[1]"));
		driver.switchTo().frame(iframe);
		
		WebElement dragelement=driver.findElement(By.xpath("//img[@alt='The chalet at the Green mountain lake']"));
		
		WebElement dragele2=driver.findElement(By.xpath("//img[@alt='On top of Kozi kopka']"));
		
		Actions action=new Actions(driver);
		
		WebElement dropelement=driver.findElement(By.id("trash"));
		
		action.dragAndDrop(dragelement, dropelement).build().perform();
		action.dragAndDrop(dragele2, dropelement).build().perform();
		
		
		

	}

}
