package Webdriver_method;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetSize_method {

	public static void main(String[] args) throws InterruptedException {
	
		
		// get size method= check the size of immediate open browser
		
      System.setProperty("webDriver.chrome.driver", "C:\\Users\\Hp\\Downloads\\chromedriver_win32");
		
		WebDriver driver = new ChromeDriver();
		
		driver.navigate().to("https://www.flipkart.com/");
		 
		driver.manage().window().maximize();
		
		Thread.sleep(5000);
		
		System.out.println(driver.manage().window().getSize());
	   
		driver.close();

	}

}
