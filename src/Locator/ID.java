package Locator;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ID {

	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webDriver.chrome.driver", "C:\\Users\\Hp\\Downloads\\chromedriver_win32");
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		driver.findElement(By.id("email")).sendKeys("Sampada");
		driver.findElement(By.id("pass")).sendKeys("123456");
	//	driver.findElement(By.id("u_0_5_hE")).click(); //we cant find this by ID bcz id change every time 
		
		driver.findElement(By.xpath("//div[@class=\"_9lsb _9ls8\"]")).click(); 
	//	driver.findElement(By.id("u_0_5_gF")).click();  //we cant find this by ID bcz login id change every time 
		Thread.sleep(5000);
		driver.close();
		
	}
}
