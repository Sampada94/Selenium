package Synchronization;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Explicitwait2 {

	static WebDriver driver;
	public static void main(String[] args) {
	
		System.setProperty("webDriver.chrome.driver", "C:\\Users\\Hp\\Downloads\\chromedriver_win32");
		 driver = new ChromeDriver();
		
		
		
		driver.manage().window().maximize();	
		
		driver.get("https://www.redbus.in/");
		
		WebDriverWait MyWait=new WebDriverWait(driver,Duration.ofSeconds(20));

		WebElement element=MyWait.until(ExpectedConditions.visibilityOfElementLocated(By.id("src")));
		
		By input1=By.id("src");
		Waitforelement(driver,input1,20).sendKeys("Mumbai");
		
		By input2=By.id("dest1");	
		Waitforelement(driver,input2,20).sendKeys("Pune");
		driver.close();
		

	}

	public static WebElement Waitforelement(WebDriver driver,By Locator,int timeout) {
		
		WebDriverWait MyWait=new WebDriverWait(driver,Duration.ofSeconds(timeout));

		MyWait.until(ExpectedConditions.presenceOfElementLocated(Locator));
		
		return driver.findElement(Locator);
		
	}
}
