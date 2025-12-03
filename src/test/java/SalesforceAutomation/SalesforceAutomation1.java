package SalesforceAutomation;
///t6
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class SalesforceAutomation1 {
	static WebDriver driver;
	public static void main(String[] args) throws InterruptedException {
		loginpage();
		usermenu();
			}

	private static void usermenu() throws InterruptedException {
		
		WebElement usermenu=driver.findElement(By.id("userNavLabel"));
		usermenu.click();
		Thread.sleep(3000);
		
		
		//WebElement logout=driver.findElement(By.xpath("//a[text()='Logout']"));
		//logout.click();
		
		//my profile
		WebElement myprofile=driver.findElement(By.xpath("//a[text()='My Profile']"));
		myprofile.click();
		Thread.sleep(4000);
		
		WebElement editprofile=driver.findElement(By.xpath("//a[@class='contactInfoLaunch editLink']"));
			editprofile.click();
		Thread.sleep(3000);
		
		WebElement iframe=driver.findElement(By.id("contactInfoContentId"));
		driver.switchTo().frame(iframe);
		
		
		WebElement about=driver.findElement(By.xpath("//a[contains(text(),'About')]" ));
		about.click();
		
		WebElement Lastname=driver.findElement(By.id("lastName"));
		Lastname.clear();
		Lastname.sendKeys("Allu");
		
		
		WebElement saveall=driver.findElement(By.xpath("//input[@value='Save All']"));
		saveall.click();
		Thread.sleep(3000);
		driver.switchTo().defaultContent();
		
		//post
		WebElement post=driver.findElement(By.xpath("//span[text()='Post']"));
		post.click();
		Thread.sleep(2000);
		
		WebElement textframe=driver.findElement(By.xpath("//iframe[@class='cke_wysiwyg_frame cke_reset']"));
		driver.switchTo().frame(textframe);
		
		WebElement textbox=driver.findElement(By.xpath("//body[@role='textbox']"));
		textbox.sendKeys("welcome to Selenium Automation");
		
		driver.switchTo().defaultContent();
		
		WebElement Share=driver.findElement(By.id("publishersharebutton"));
		Share.click();
		Thread.sleep(2000);
		//file
		WebElement File=driver.findElement(By.xpath("//span[text()='File']"));
		File.click();
		Thread.sleep(2000);
		
		WebElement Fileupload=driver.findElement(By.id("chatterUploadFileAction"));
		Fileupload.click();
		Thread.sleep(2000);
		
		WebElement choosefile=driver.findElement(By.id("chatterFile"));
		choosefile.sendKeys("C:\\Users\\sirir\\OneDrive\\Pictures\\133954238508349383.jpg" );
		Thread.sleep(2000);
		
		WebElement Sharebutton=driver.findElement(By.id("publishersharebutton"));
		Sharebutton.click();
		
		
		//add photo
		WebElement profilephoto=driver.findElement(By.className("chatter-photo"));
		Actions action=new Actions(driver);
		action.moveToElement(profilephoto).build().perform();
		Thread.sleep(2000);
		
		
		
		
		WebElement addphoto=driver.findElement(By.xpath("//a[text()='Add Photo']"));
			addphoto.click();
		Thread.sleep(2000);
		
		WebElement photocontentframe=driver.findElement(By.id("uploadPhotoContentId"));
		driver.switchTo().frame(photocontentframe);
		Thread.sleep(2000);
				
		WebElement uploadphoto=driver.findElement(By.className("fileInput"));
		uploadphoto.sendKeys("C:\\Users\\sirir\\OneDrive\\Desktop\\pics\\download.jpg");
		Thread.sleep(5000);
		
		WebElement save=driver.findElement(By.id("j_id0:uploadFileForm:uploadBtn"));
		save.click();
	
		Thread.sleep(2000);
		
		
	
		WebElement photocroparea=driver.findElement(By.className("imgCrop_dragArea"));
		Actions crop=new Actions(driver);
		crop.clickAndHold(photocroparea).moveByOffset(14, 177).release().build().perform();
		
		WebElement save1=driver.findElement(By.id("j_id0:j_id7:save"));
		save1.click();
		
		driver.switchTo().defaultContent();
		
		Thread.sleep(2000);
				
	}

	private static void loginpage() {
		WebDriverManager.chromedriver().setup();
		driver=new ChromeDriver();
		driver.get("https://orgfarm-9ceae230c4-dev-ed.develop.my.salesforce.com/secur/frontdoor.jsp?sid=0Dg5000000BxkA!AQEAQNdtPFk8AVmKj.Aac4YEYurywOM5bRYN52QOF69uaAJpb6AEKlCJVf3uZBOAdmA6_.FLLWNQsRjkVxqk5GI7puoOH3dQ");
		//driver.manage().window().maximize();
		WebElement username=driver.findElement(By.id("username"));
		username.sendKeys("allu.siree214@agentforce.com ");
		WebElement password=driver.findElement(By.id("password"));
		password.sendKeys("Salesforce19");
						
		//WebElement rememberme=driver.findElement(By.name("rememberUn"));
		//rememberme.click();
		
		WebElement login=driver.findElement(By.id("Login"));
		login.click();  
		
				
		try {
			Thread.sleep(20000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		WebElement verify=driver.findElement(By.id("save"));
		
		verify.click();
		try {
			Thread.sleep(30000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
			
		
	}	

}