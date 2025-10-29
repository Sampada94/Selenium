package WebElement_Method;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Clear_method {

	public static void main(String[] args) throws InterruptedException {
		
		// 2. clear method = used to clear value in the text field 
		
		System.setProperty("webDriver.chrome.driver", "C:\\Users\\Hp\\Downloads\\chromedriver_win32");
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com/");
		
		driver.findElement(By.id("email")).sendKeys("Sampada@gmail.com");
		
		driver.findElement(By.id("pass")).sendKeys("12345");
		
		Thread.sleep(5000);
		driver.findElement(By.id("email")).clear();
		
		
		driver.findElement(By.id("pass")).clear();
		
		driver.findElement(By.id("email")).sendKeys("Sampada");
		driver.findElement(By.id("pass")).sendKeys("98765");
		
		driver.findElement(By.xpath("//button[@class=\"_42ft _4jy0 _6lth _4jy6 _4jy1 selected _51sy\"]")).click();
		
		Thread.sleep(5000);
		driver.close();
		

	}

}
