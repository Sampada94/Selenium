package Webdriver_method;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class Close_method {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webDriver.chrome.driver", "C:\\Users\\Hp\\Downloads\\chromedriver_win32");
		WebDriver driver = new ChromeDriver();
		
		// Close method = to close the current open browser
		
		driver.get("https://www.flipkart.com/");
		
         Thread.sleep(5000);
		driver.close();
		
	}
}
