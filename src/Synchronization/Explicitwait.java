package Synchronization;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Explicitwait {

	public static void main(String[] args) {


		System.setProperty("webDriver.chrome.driver", "C:\\Users\\Hp\\Downloads\\chromedriver_win32");
		WebDriver driver = new ChromeDriver();
		
		
		
		driver.manage().window().maximize();	
		
		driver.get("https://www.redbus.in/");
		
		WebDriverWait MyWait=new WebDriverWait(driver,Duration.ofSeconds(20));

		WebElement element=MyWait.until(ExpectedConditions.visibilityOfElementLocated(By.id("src")));
		
		element.sendKeys("Mumbai");
		
        WebElement element1=MyWait.until(ExpectedConditions.visibilityOfElementLocated(By.id("dest")));   //wrong id
		
		element1.sendKeys("Pune");
		
		driver.close();
		
	}
}
