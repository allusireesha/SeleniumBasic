package Com.training.selenium;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class withoutwebdrivermanager {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		// 1️⃣ Set the path to your ChromeDriver manually
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\sirir\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
       
        //C://Users//sirir//Downloads//chromedriver-win64//chromedriver-win64//chromedriver.exe
        
        // 2️⃣ Create ChromeDriver instance
        WebDriver driver = new ChromeDriver();
        driver.get("https://google.com");
        Thread.sleep(3000); 
        //driver.quit();
	}

}
