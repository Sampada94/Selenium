package IFrame;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class IFrame2 {

	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webDriver.chrome.driver", "C:\\Users\\Hp\\Downloads\\chromedriver_win32");

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demo.automationtesting.in/Frames.html");	
		
		driver.switchTo().frame("singleframe");
		Thread.sleep(3000);
		driver.findElement(By.xpath("//input[@type=\"text\"]")).click();
		
		
		driver.switchTo().defaultContent();
		// defaultContent() it is method which is nevigate from iframe to main page
		driver.findElement(By.xpath("//a[@href=\"Index.html\"]")).click();  // home page
		
		Thread.sleep(3000);
		driver.close();
	}

}
