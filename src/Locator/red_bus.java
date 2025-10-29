package Locator;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class red_bus {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webDriver.chrome.driver", "C:\\Users\\Hp\\Downloads\\chromedriver_win32");
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://www.redbus.in/");	

		driver.findElement(By.xpath("//input[@class=\"db\"]")).sendKeys("Mumbai");
		driver.findElement(By.xpath("//input[@data-message=\"Please enter a destination city\"]")).sendKeys("Pune");
	driver.findElement(By.xpath("//input[@data-caleng=\"26-May-2023\"]")).click();
		//driver.findElement(By.xpath("//div[@class=\"fl search-box date-box gtm-onwardCalendar\"]")).click();
		
		driver.findElement(By.xpath("//button[text()=\"Search Buses\"]")).click();
		
		Thread.sleep(5000);
		driver.close();
		
		
	}

}
