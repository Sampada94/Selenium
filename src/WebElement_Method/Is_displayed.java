package WebElement_Method;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Is_displayed {

	public static void main(String[] args) throws InterruptedException {
	
		System.setProperty("webDriver.chrome.driver", "C:\\Users\\Hp\\Downloads\\chromedriver_win32");
		WebDriver driver = new ChromeDriver();
		driver.get("https://app.hubspot.com/login/?");
		
		//driver.findElement(By.xpath("//input[@type=\"email\"]")).sendKeys("Sampada94@gmail.com");
		
	//	driver.findElement(By.xpath("//input[@type=\"password\"]")).sendKeys("12345");
		
//		WebElement Input = driver.findElement(By.xpath("//input[@type=\"email\"]"));
		
//		System.out.println(Input.isDisplayed());
		
		boolean button = driver.findElement(By.xpath("//input[@type=\"email\"]")).isSelected();
		System.out.println(button);
		
		Thread.sleep(5000);
		driver.close();
		
		

	}

}
