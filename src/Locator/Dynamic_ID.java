package Locator;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Dynamic_ID {

	public static void main(String[] args) {
		
		System.setProperty("webDriver.chrome.driver", "C:\\Users\\Hp\\Downloads\\chromedriver_win32");
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com/");

		driver.findElement(By.id("email")).sendKeys("Sampada@gmail.com");

	}

}
