package Webdriver_method;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

public class GetCurrentURL_method {

	public static void main(String[] args) {
		
		System.setProperty("webDriver.chrome.driver", "C:\\Users\\Hp\\Downloads\\chromedriver_win32");
		RemoteWebDriver driver = new ChromeDriver();
		
	    driver.get("https://www.flipkart.com/");
	    String URL = driver.getCurrentUrl();
	    System.out.println(URL);
	    
	    if(URL.equals("https://www.flipkart.com/")) {
	    	System.out.println("Correct URL");
	    }
	    else {
	    	System.out.println("Incorrect URL");
	    }
	    driver.close();
	    
	}
	
}
