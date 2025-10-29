package Locator;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xoath_by_contains {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webDriver.chrome.driver", "C:\\Users\\Hp\\Downloads\\chromedriver_win32");
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://www.facebook.com/");
		driver.findElement(By.xpath("//input[@class=\"inputtext _55r1 _6luy\"]")).sendKeys("Sghadashi94@gmail.com");
		
		driver.findElement(By.xpath("//input[@type=\"password\"]")).sendKeys("123456");
		
		driver.findElement(By.xpath("//div[@class=\"_9lsb _9ls8\"]")).click();
		
		//Xpath by contains - 1. xpath by text
		
		// Create a Page 

		
		//driver.findElement(By.xpath("//a[contains(text(),\"Create a Page\")]")).click();
		
		// Xpath by contains - 2. xpath by  attributes
		// Create a Page
	
		driver.findElement(By.xpath("//a[contains(@href,\"/pages/create/?ref_type=registration_form\")]")).click();
		

		Thread.sleep(5000);
		
		driver.close();
		

	}

}
