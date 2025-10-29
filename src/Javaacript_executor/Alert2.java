package Javaacript_executor;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Alert2 {

	public static void main(String[] args) throws InterruptedException {


		System.setProperty("webDriver.chrome.driver", "C:\\Users\\Hp\\Downloads\\chromedriver_win32");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();	

		driver.get("https://www.facebook.com/");

		JavascriptExecutor Js=(JavascriptExecutor)driver;

		WebElement username=driver.findElement(By.xpath("//input[@id=\"email\"]"));
		WebElement password=driver.findElement(By.xpath("//input[@type=\"password\"]"));
		WebElement loginButton=driver.findElement(By.xpath("//button[@name=\"login\"]"));
	
		username.sendKeys("Sampada");
		password.sendKeys("12345");
		loginButton.click();
		Thread.sleep(2000);

		Alerts.GenerateAlerts(driver,"Username and password is incoorect");
		
		Thread.sleep(3000);
		
		
		driver.switchTo().alert().accept();
		
		Thread.sleep(4000);
		driver.close();

	}

}
