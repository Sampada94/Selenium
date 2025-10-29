package Webdriver_method;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

public class Get_method {

	public static void main(String[] args) {
		
		System.setProperty("webDriver.chrome.driver", "C:\\Users\\Hp\\Downloads\\chromedriver_win32");
		RemoteWebDriver driver = new ChromeDriver();
		
		// Get method = used to open application or enter the URL on webbrowser
		
		driver.get("https://www.flipkart.com/");
		
	
	}
}
