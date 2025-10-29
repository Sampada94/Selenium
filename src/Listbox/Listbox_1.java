package Listbox;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Listbox_1 {

	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webDriver.chrome.driver", "C:\\Users\\Hp\\Downloads\\chromedriver_win32");

		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.facebook.com/");	
		driver.manage().window().maximize();
	
		//Creat new ac
		
		driver.findElement(By.xpath("//a[contains(text(),'Create new account')]")).click();
		Thread.sleep(4000);
		
		//first name
		driver.findElement(By.xpath("//input[@class=\"inputtext _58mg _5dba _2ph-\"]")).sendKeys("Arjun");
		
		//surname
		driver.findElement(By.xpath("//input[@name=\"lastname\"]")).sendKeys("Ghadashi");
		
		//mobile no
		driver.findElement(By.xpath("//input[@name=\"reg_email__\"]")).sendKeys("74569");
		
		//New password
		driver.findElement(By.xpath("//input[@data-type=\"password\"]")).sendKeys("12345");
		
		//day
		driver.findElement(By.id("day")).click();
		driver.findElement(By.xpath("//option[@value=\"24\"]")).click();
		
		//month
		driver.findElement(By.id("month")).click();
		driver.findElement(By.xpath("//option[contains(text(),'Dec')]")).click();
		
		//year
		driver.findElement(By.id("year")).click();
		driver.findElement(By.xpath("//option[@value=\"2000\"]")).click();
		
		//female
		driver.findElement(By.xpath("//label[@class=\"_58mt\"]")).click();
		
		Thread.sleep(4000);
		driver.quit();
		
		

		
	}

}
