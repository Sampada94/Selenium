package WebElement_Method;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SendKeys_method {

	public static void main(String[] args) throws InterruptedException {
		
		// webelement method - it is an interface used to perform action on element present in a browser.
		
		// 1. senKeys method = used to enter the value in input field
		
		System.setProperty("webDriver.chrome.driver", "C:\\Users\\Hp\\Downloads\\chromedriver_win32");
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com/");
		
		driver.findElement(By.id("email")).sendKeys("Sampada@gmail.com");
		
		driver.findElement(By.id("pass")).sendKeys("12345");
		
		driver.findElement(By.xpath("//button[@class=\"_42ft _4jy0 _6lth _4jy6 _4jy1 selected _51sy\"]")).click();
		
		Thread.sleep(5000);
		driver.close();
		

	}

}
