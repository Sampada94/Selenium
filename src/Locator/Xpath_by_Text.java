package Locator;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpath_by_Text {

	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webDriver.chrome.driver", "C:\\Users\\Hp\\Downloads\\chromedriver_win32");
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://www.facebook.com/");
		driver.findElement(By.xpath("//input[@class=\"inputtext _55r1 _6luy\"]")).sendKeys("Sghadashi94@gmail.com");
		
		driver.findElement(By.xpath("//input[@type=\"password\"]")).sendKeys("123456");
		
		driver.findElement(By.xpath("//div[@class=\"_9lsb _9ls8\"]")).click();
		
		//xpath by text
		
		//1 forgotten password
		
		//driver.findElement(By.xpath("//a[text()=\"Forgotten password?\"]")).click();
		
		//2 log in

	//	driver.findElement(By.xpath("//button[text()=\"Log in\"]")).click();
		
		// 3 create new ac
	//	driver.findElement(By.xpath("//a[text()=\"Create new account\"]")).click();
		
		// 4create a page
		driver.findElement(By.xpath("//a[text()=\"Create a Page\"]")).click();
		
		Thread.sleep(5000);
		
		driver.close();
		
	}
}
