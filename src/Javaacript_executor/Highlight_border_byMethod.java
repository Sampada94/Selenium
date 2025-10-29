package Javaacript_executor;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Highlight_border_byMethod {

	public static void main(String[] args) throws InterruptedException {
		

		System.setProperty("webDriver.chrome.driver", "C:\\Users\\Hp\\Downloads\\chromedriver_win32");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();	
		
		driver.get("https://www.facebook.com/");
		
		
		
		WebElement logo=driver.findElement(By.xpath("//img[@class=\"fb_logo _8ilh img\"]"));
		WebElement email=driver.findElement(By.xpath("//input[@name=\"email\"]"));
		WebElement password=driver.findElement(By.xpath("//input[@type=\"password\"]"));
		
		Highlight_border_byMethod.drawborder(driver,logo);
		Highlight_border_byMethod.drawborder(driver,email);
		Highlight_border_byMethod.drawborder(driver,password);
		
		Thread.sleep(3000);
		driver.close();

	}

  public static void drawborder(WebDriver driver,WebElement element) {
	
	  JavascriptExecutor Js=(JavascriptExecutor)driver;
	  Js.executeScript("arguments[0].style.border='10px solid red'", element);
	  Js.executeScript("arguments[0].style.background='yellow'",element);
	  
}
}
