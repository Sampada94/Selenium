package Practive_19_5;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class Get_Method {

	public static void main(String[] args) throws InterruptedException {
		
	//	1.get method 
		
		
		 System.setProperty("webDriver.chrome.driver", "C:\\Users\\Hp\\Downloads\\chromedriver_win32");
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com/");
		
		Thread.sleep(4000);
		
		// 2. close method
		  driver.close();
		  
		 
		  
	}
}
