package Popups;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Permission_popup {

	public static void main(String[] args) throws InterruptedException {

		// to allow or block popup display 

		ChromeOptions option=new ChromeOptions();
		option.addArguments("--disable-notifications");
		
		
//		System.setProperty("webDriver.chrome.driver", "C:\\Users\\Hp\\Downloads\\chromedriver_win32");
		System.setProperty("webDriver.chrome.driver","\"C:\\chromedriver-win32\"");

		WebDriver driver = new ChromeDriver(option);
		driver.manage().window().maximize();
		driver.get("https://www.hdfcbank.com/");
		Thread.sleep(3000);
		driver.close();

	}

}
