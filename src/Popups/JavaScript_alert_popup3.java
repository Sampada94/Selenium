package Popups;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class JavaScript_alert_popup3 {

	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webDriver.chrome.driver", "C:\\Users\\Hp\\Downloads\\chromedriver_win32");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://the-internet.herokuapp.com/javascript_alerts");
		
		//alert is an interface so we cant create object
		
		driver.findElement(By.xpath("//button[contains(text(),'Click for JS Prompt')]")).click();
		Thread.sleep(3000);
		
		// getText method - used to get text present in popup
		// sendkeys method 
		Alert text=driver.switchTo().alert();
		
		System.out.println("Alert msg : "+text.getText());
		
		Thread.sleep(3000);
		
		text.sendKeys("Sampada");
		text.accept();
	
		boolean text1=driver.findElement(By.xpath("//p[@id=\"result\"]")).isDisplayed();
		System.out.println(text1);
		
		Thread.sleep(3000);
		driver.close();
		

	}

}
