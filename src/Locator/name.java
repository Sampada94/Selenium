package Locator;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class name {

	public static void main(String[] args) throws InterruptedException {
	
		System.setProperty("webDriver.chrome.driver", "C:\\Users\\Hp\\Downloads\\chromedriver_win32");
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		driver.findElement(By.name("email")).sendKeys("Sampada");
		driver.findElement(By.name("pass")).sendKeys("123456");

		
		driver.findElement(By.xpath("//div[@class=\"_9lsb _9ls8\"]")).click();
		Thread.sleep(5000);
		driver.close();

	}

}
