package Popups;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class JavaScript_alert_popup {

	public static void main(String[] args) throws InterruptedException {
		
		//Javascript alert popup or confirmation popup
		// we can not inspect the element present in popup
		// these popup contain ok button or cancle button & text
		// also contain symbol like !
		
	//	System.setProperty("webDriver.chrome.driver", "C:\\Users\\Hp\\Downloads\\chromedriver_win32");
		System.setProperty("webDriver.chrome.driver","\"C:\\chromedriver-win32\"");

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://the-internet.herokuapp.com/javascript_alerts");
		
		//alert is an interface so we cant create object
		// contain abstract method like - 
		// 1 accept method - use to click on OK button
		// 2 dismiss method - use to click on cancle button
		// 3 getText methos - used to get text present in the alert popup
		// 4 senKeys method - used to send data
		
		driver.findElement(By.xpath("//button[contains(text(),'Click for JS Alert')]")).click();
		Thread.sleep(3000);
		
		driver.switchTo().alert().accept();
		
		Thread.sleep(3000);
		// afetr click on java alert tab then click on ok then find path of result
		
		boolean text=driver.findElement(By.xpath("//p[@id=\"result\"]")).isDisplayed();
		System.out.println(text);
		
		Thread.sleep(3000);
		driver.close();
		
				

	}

}
