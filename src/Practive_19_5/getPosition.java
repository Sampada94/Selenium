package Practive_19_5;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class getPosition {
public static void main(String[] args) {
	
	System.setProperty("webDriver.chrome.driver", "C:\\Users\\Hp\\Downloads\\chromedriver_win32");
	WebDriver driver = new ChromeDriver();
	
	driver.get("https://www.facebook.com/");
	
	System.out.println(driver.manage().window().getPosition());
	driver.close();
}
}
