package Practice_1_june;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Webdriver_method {

	public static void main(String[] args) throws InterruptedException {
	
System.setProperty("webDriver.chrome.driver", "C:\\Users\\Hp\\Downloads\\chromedriver_win32");
		
		WebDriver driver = new ChromeDriver();
		
		// get method
		driver.get("https://www.facebook.com/");
		
		// maximize method
		driver.manage().window().maximize();
		
		// getTitle method
		String title = driver.getTitle();
		System.out.println(title);
		String expected_title="Facebook – log in or sign up";
		if(title.equals(expected_title)) {
			System.out.println("Correct Title");
		}
		else {
			System.out.println("Incorrect Title");
			
		}
		
		//getCurrentUrl
		
		String URL = driver.getCurrentUrl();
		System.out.println(URL);
		
		String Expected_URL="https://www.facebook.com/";
		if(URL.equals(Expected_URL)) {
			System.out.println("Coreect URL");
		}
		else {
			System.out.println("Incorrect URL");
		}
		
		
		// navigate method
//		driver.navigate().to("https://www.google.com/");
//		Thread.sleep(5000);
//		driver.navigate().to("https://www.flipkart.com/");
//		Thread.sleep(5000);
//		driver.navigate().back();
//		Thread.sleep(5000);
//		driver.navigate().forward();
//		Thread.sleep(5000);
//		driver.navigate().refresh();
		
		
		//set size method
		driver.navigate().to("https://www.google.com/");
		Dimension D1=new Dimension(400,500);
		driver.manage().window().setSize(D1);
		
		Thread.sleep(5000);
		
		//get size method
		System.out.println(driver.manage().window().getSize());
		
		//Set position method
		Point P1 = new Point(400,500);
		driver.manage().window().setPosition(P1);
		
		// get Position method
		System.out.println(driver.manage().window().getPosition());
		Thread.sleep(5000);
		
		//quit method
		driver.quit();
		
		
		// close method
	//	driver.close();
		

		
	}

	
		

}
