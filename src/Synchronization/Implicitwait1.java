package Synchronization;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Implicitwait1 {

	@SuppressWarnings("deprecation")
	public static void main(String[] args) {
		
		System.setProperty("webDriver.chrome.driver", "C:\\Users\\Hp\\Downloads\\chromedriver_win32");
		WebDriver driver = new ChromeDriver();
		
//		driver.manage().timeouts().implicitlyWait(20,TimeUnit.SECONDS);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.manage().window().maximize();	
		String URL="https://www.facebook.com/";
		driver.get(URL);
		
		driver.findElement(By.id("email")).sendKeys("Sampada");
		driver.findElement(By.id("pass1")).sendKeys("Sampada");

		driver.close();
		
	}

}
