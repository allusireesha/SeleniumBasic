package Com.training.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class ToolTipExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriverManager.chromedriver().setup();
		ChromeOptions options=new ChromeOptions();
		options.addArguments("--incognito");
		
		ChromeDriver driver = new ChromeDriver(options);
		driver.get(" https://selenium-prd.firebaseapp.com");
		//driver.manage().window().maximize();
		
		driver.findElement(By.id("email_field")).sendKeys("admin123@gmail.com");
		driver.findElement(By.id("password_field")).sendKeys("admin123");
		driver.findElement(By.xpath("//button[text()='Login to Account']")).click();
		
		try {
			Thread.sleep(3000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		driver.findElement(By.xpath("//a[text()='Home']")).click();
		//mouse hover to interactions
		WebElement interactions=driver.findElement(By.xpath("//button[contains(text(),'Intractions')]"));
		Actions action=new Actions(driver);
		action.moveToElement(interactions).build().perform();
		//tool tip
		WebElement t1=driver.findElement(By.xpath("//a[text()='Tool Tip']"));
		t1.click();
		//top tool tip
		WebElement toptooltip=driver.findElement(By.xpath("//div[contains(text(),'Top')]"));
		Actions act=new Actions(driver);
		act.moveToElement(toptooltip).build().perform();
		//top 
		WebElement topt=driver.findElement(By.xpath("//span[@class='tooltiptextt']"));
		String toptext=topt.getText();
		
		System.out.println(toptext);
		
		
		
		String expectedtooltip="Top";
		if(expectedtooltip.equalsIgnoreCase(toptext)) {
			System.out.println("tooltip matched");
		}else {
			System.out.println("tool tip mismatch");
		}
		
		
		

	}

}
