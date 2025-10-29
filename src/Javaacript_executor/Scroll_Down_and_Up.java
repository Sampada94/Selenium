package Javaacript_executor;


import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class Scroll_Down_and_Up {

	public static void main(String[] args) throws InterruptedException {
		
		// Java Script executor is an interface that helps to execute javaScript through selenium webDriver.
		// There are two methods: 1) executeScript   2) ExecuteAsyncScript
		//When the locator like xpath CSS are not work then use javaScriptExecutor
		
		// To perform an desired operation on a web element
		//1. click action
		//2 SenKeys
		//3 Scrolling page (Up & down , left, right)
		//4.Generate alert info
		//5.drawing border around the element
		
		// only need to import script in javaScriptExecutor
		
		
		System.setProperty("webDriver.chrome.driver", "C:\\Users\\Hp\\Downloads\\chromedriver_win32");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();	
		
		driver.get("https://www.w3schools.com/");
		
		// driver is a refVar of WebDriver interface & javascriptExecutor is diff interface .
		// so webDriver interface didnt allow to use ref variable ie driver in JavascriptExecutor interface 
		// so we used (JavascriptExecutor)driver like this
		JavascriptExecutor Js=(JavascriptExecutor)driver;
		
		//scroll down
//		Js.executeScript("String object", "string args");
		Js.executeScript("window.scrollBy(0,10000)","");
		
		Thread.sleep(3000);
		
		// scroll up
		Js.executeScript("window.scrollBy(0,-2000)","");
		
		Thread.sleep(3000);
		driver.close();
		
		
	}

}
