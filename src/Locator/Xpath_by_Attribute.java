package Locator;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpath_by_Attribute {

	public static void main(String[] args) {
		System.setProperty("webDriver.chrome.driver", "C:\\Users\\Hp\\Downloads\\chromedriver_win32");
		WebDriver driver = new ChromeDriver();
		
		driver.get(System.setProperty("webDriver.chrome.driver", "C:\\Users\\Hp\\Downloads\\chromedriver_win32"));
	
		driver.get("https://www.orangehrm.com/");

	
	driver.findElement(By.xpath("//input[@class=\"inputtext _55r1 _6luy\" ]")).sendKeys("Sghadashi94@gmail.com");
	
	driver.close();
	
	
	
	}

}
