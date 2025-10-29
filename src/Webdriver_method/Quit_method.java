package Webdriver_method;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Quit_method {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webDriver.chrome.driver", "C:\\Users\\Hp\\Downloads\\chromedriver_win32");
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.flipkart.com/");
		
		driver.manage().window().maximize();
		
	    
	    Thread.sleep(5000);
	   
	    driver.findElement(By.xpath("//input[@class='_2IX_2- VJZDxU']"));
	    Thread.sleep(5000);
	    driver.quit();


	}
	
}
