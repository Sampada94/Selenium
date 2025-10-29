package Assignement_4;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class IFrame {

	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webDriver.chrome.driver", "C:\\Users\\Hp\\Downloads\\chromedriver_win32");

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoqa.com/frames");
		
		driver.switchTo().frame("frame1");
		Thread.sleep(3000);
		String text=driver.findElement(By.xpath("//h1[contains(text(),'This is a sample page')]")).getText();

		System.out.println(text);
		
		Thread.sleep(3000);
		driver.close();
		
	}

}
