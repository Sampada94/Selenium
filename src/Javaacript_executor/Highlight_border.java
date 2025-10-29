package Javaacript_executor;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Highlight_border {

	public static void main(String[] args) throws InterruptedException {


		System.setProperty("webDriver.chrome.driver", "C:\\Users\\Hp\\Downloads\\chromedriver_win32");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();	
		
		driver.get("https://www.facebook.com/");
		
		JavascriptExecutor Js=(JavascriptExecutor)driver;
		
		WebElement logo=driver.findElement(By.xpath("//img[@class=\"fb_logo _8ilh img\"]"));
		WebElement email=driver.findElement(By.xpath("//input[@name=\"email\"]"));
		
		Js.executeScript("arguments[0].style.border='10px solid red'", logo);
		Js.executeScript("arguments[0].style.border='5px solid green'",email);
		
		Thread.sleep(3000);
		driver.close();
	}

}
