package Demo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class Demo1 {

	public static void main(String[] args) {
	
		//	System.setProperty("webDriver.chrome.driver", "C:\\Users\\Hp\\Downloads\\chromedriver_win32");
	
		System.setProperty("webDriver.chrome.driver","\"C:\\chromedriver-win32\"");

		WebDriver driver = new ChromeDriver();
	
		driver.get("http://www.redbus.in/");
		
	}
}