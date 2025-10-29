package WebElement_Method;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Clear_method2 {

	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webDriver.chrome.driver", "C:\\Users\\Hp\\Downloads\\chromedriver_win32");
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com/");
		
		WebElement username=driver.findElement(By.id("email"));
		
		WebElement password=driver.findElement(By.id("pass"));
		
		username.sendKeys("Sampada");
		password.sendKeys("12345");
		
		Thread.sleep(5000);
		username.clear();
		username.sendKeys("Akshay");
		
		password.clear();
		password.sendKeys("963258");
		
		Thread.sleep(5000);
		driver.close();
		
		
		
		
		
		
	}
}
