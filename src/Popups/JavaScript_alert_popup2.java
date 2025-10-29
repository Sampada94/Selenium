package Popups;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class JavaScript_alert_popup2 {

	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webDriver.chrome.driver", "C:\\Users\\Hp\\Downloads\\chromedriver_win32");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://the-internet.herokuapp.com/javascript_alerts");
		
		//alert is an interface so we cant create object
		
		driver.findElement(By.xpath("//button[contains(text(),'Click for JS Confirm')]")).click();
		Thread.sleep(3000);
		
		// dissmiss abstract method - used to cancle the popup 
		driver.switchTo().alert().dismiss();
		
		Thread.sleep(3000);
		// afetr click on Click for JS Confirm then click on ok then find path of result
		
		boolean text=driver.findElement(By.xpath("//p[@id=\"result\"]")).isDisplayed();
		System.out.println(text);
		
		Thread.sleep(3000);
		driver.close();
		

	}

}
