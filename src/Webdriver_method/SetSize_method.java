package Webdriver_method;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SetSize_method {

	public static void main(String[] args) throws InterruptedException {
		
		
		// Set size method =used to change the size of browser which accept dimension arguments 
		
        System.setProperty("webDriver.chrome.driver", "C:\\Users\\Hp\\Downloads\\chromedriver_win32");
		
		WebDriver driver = new ChromeDriver();
		
		driver.navigate().to("https://www.flipkart.com/");
		 
		driver.manage().window().maximize();
		
		Thread.sleep(5000);
		
		Dimension D1 = new Dimension(500,600);
		
		driver.manage().window().setSize(D1);
		
		Thread.sleep(5000);
		
		System.out.println(driver.manage().window().getSize());
	   
		driver.close();
		
	}
}
