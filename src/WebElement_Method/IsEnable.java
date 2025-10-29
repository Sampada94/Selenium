package WebElement_Method;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class IsEnable {

	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webDriver.chrome.driver", "C:\\Users\\Hp\\Downloads\\chromedriver_win32");

		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.facebook.com/");	
	
		//login
		boolean Lbutton=driver.findElement(By.xpath("//button[@name=\"login\"]")).isEnabled();
		System.out.println(Lbutton);
		
		Thread.sleep(4000);
		driver.close();
		

	}

}
