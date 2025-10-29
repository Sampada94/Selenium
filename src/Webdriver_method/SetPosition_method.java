package Webdriver_method;


import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SetPosition_method {

	public static void main(String[] args) throws InterruptedException {
      
		// Set position method = use to change the position of browser which accept point arguments
		
		System.setProperty("webDriver.chrome.driver", "C:\\Users\\Hp\\Downloads\\chromedriver_win32");
		
		WebDriver driver = new ChromeDriver();
		Thread.sleep(5000);
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");
		
		 Point P1 = new Point(500,600);
		
		driver.manage().window().setPosition(P1);
		
		Thread.sleep(5000);
		
		System.out.println(driver.manage().window().getPosition());
	   
		driver.close();

	}

}
