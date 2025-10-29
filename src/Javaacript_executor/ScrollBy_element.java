package Javaacript_executor;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScrollBy_element {

	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webDriver.chrome.driver", "C:\\Users\\Hp\\Downloads\\chromedriver_win32");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();	
		
		driver.get("https://www.w3schools.com/");
		
		JavascriptExecutor Js=(JavascriptExecutor)driver;
		
	    WebElement name=driver.findElement(By.xpath("//h1[contains(text(),'W3Schools Spaces')]"));
	    
	    //scroll by element
	    Js.executeScript("arguments[0].scrollIntoView();",name);
	    
	    
	}

}
