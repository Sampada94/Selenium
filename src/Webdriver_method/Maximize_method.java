package Webdriver_method;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class Maximize_method {

	public static void main(String[] args) throws InterruptedException {
		
		//maximize method = to maximize the browser
		
		System.setProperty("webDriver.chrome.driver", "C:\\Users\\Hp\\Downloads\\chromedriver_win32");
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
	    driver.get("https://www.flipkart.com/");
	    Thread.sleep(8000);
	    driver.close();

	}

}
