package IFrame;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class IFrame1 {

	public static void main(String[] args) throws InterruptedException {
	
		System.setProperty("webDriver.chrome.driver", "C:\\Users\\Hp\\Downloads\\chromedriver_win32");

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.w3schools.com/js/tryit.asp?filename=tryjs_myfirst");	
		
		// to handle IFrame using selenium webdriver we need to switch selenium focus from main page to frame  
		
		// driver.switchTo().frame("Frame Id"); frame ID - mention in iframe path id=iframeResult
		driver.switchTo().frame("iframeResult");
		Thread.sleep(3000);
		driver.findElement(By.xpath("//button[@type=\"button\"]")).click();
		//without using switch to iframe statement if we run the program then it will throw noSuchElement exception
		
		driver.switchTo().defaultContent();
		// defaultContent() it is method which is nevigate from iframe to main page
		driver.findElement(By.xpath("//a[@id=\"tryhome\"]")).click();  // home page
		
		Thread.sleep(3000);
		driver.quit();
		
		
		
		
		
		
		}

}
