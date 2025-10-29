package Javaacript_executor;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScrollUpDown_tillEnd {

	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webDriver.chrome.driver", "C:\\Users\\Hp\\Downloads\\chromedriver_win32");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();	
		
		driver.get("https://www.w3schools.com/");
		
		Thread.sleep(2000);
		JavascriptExecutor Js=(JavascriptExecutor)driver;
		
		//Scroll down till bottom
		Js.executeScript("window.scrollBy(0,document.body.scrollHeight)","");
		Thread.sleep(6000);
		//Scroll up till starting point
		Js.executeScript("document.documentElement.scrollTop=0", "");
		
		Thread.sleep(5000);
		driver.close();
		
	}

}
