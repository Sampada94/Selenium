package Webdriver_method;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetPosition_method {

	public static void main(String[] args) throws InterruptedException {
	
		// Get position method = to check the position of the browser in terms of X & Y cordinate 
		
       System.setProperty("webDriver.chrome.driver", "C:\\Users\\Hp\\Downloads\\chromedriver_win32");
		
		WebDriver driver = new ChromeDriver();
		Thread.sleep(5000);
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");
		Thread.sleep(5000);
		
		System.out.println(driver.manage().window().getPosition());
	   
		driver.close();

	}

}
