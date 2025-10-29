package Popups;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Authentication_popup {

	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webDriver.chrome.driver", "C:\\Users\\Hp\\Downloads\\chromedriver_win32");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
				
		driver.get("https://admin:admin@the-internet.herokuapp.com/basic_auth");
	
		String text=driver.findElement(By.xpath("  //p[contains(text(),' Congratulations! You must have the proper credentials.')]")).getText();
	
		System.out.println(text);
		Thread.sleep(3000);
		driver.close();
		

	}

}
