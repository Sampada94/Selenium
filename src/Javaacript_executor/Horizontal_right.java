package Javaacript_executor;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Horizontal_right {

	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webDriver.chrome.driver", "C:\\Users\\Hp\\Downloads\\chromedriver_win32");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();	
		
		driver.get("https://blog.hubspot.com/website/horizontal-scrolling");
		
		JavascriptExecutor Js=(JavascriptExecutor)driver;
		
		// scroll left to right
		Js.executeScript("window.scrollBy(20000,0)","");
		
		Thread.sleep(3000);
		
		// scroll right to left
		Js.executeScript("window.scrollBy(-2000,0)","");
		

		Thread.sleep(3000);
		driver.close();
	}

}
