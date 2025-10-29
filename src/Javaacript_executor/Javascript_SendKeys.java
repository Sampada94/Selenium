package Javaacript_executor;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Javascript_SendKeys {

	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webDriver.chrome.driver", "C:\\Users\\Hp\\Downloads\\chromedriver_win32");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();	
		
		driver.get("https://www.facebook.com/");
		
		JavascriptExecutor Js=(JavascriptExecutor)driver;
		
		WebElement username=driver.findElement(By.xpath("//input[@id=\"email\"]"));
		WebElement password=driver.findElement(By.xpath("//input[@type=\"password\"]"));
		
		//1st way 
		
//		Js.executeScript("document.getElementById('email').value='Sampada123';");
//		Js.executeScript("document.getElementById('pass').value='Sampada123';");
		
		//2nd way
		Js.executeScript("arguments[0].value='"+"Sampada123"+"';",username);
		Js.executeScript("arguments[0].value='"+"Sampada123"+"';",password);

		Thread.sleep(4000);
		driver.close();
	}

}
