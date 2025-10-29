package Popups;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FileUploading_window_popup {

	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webDriver.chrome.driver", "C:\\Users\\Hp\\Downloads\\chromedriver_win32");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
				
		driver.get("https://the-internet.herokuapp.com/upload");
		
		driver.findElement(By.xpath("//input[@id=\"file-upload\"]")).sendKeys("C:\\Users\\Hp\\eclipse-workspace\\Selenium\\TestData\\Book1.xlsx");
		Thread.sleep(3000);
		driver.findElement(By.xpath("//input[@value=\"Upload\"]")).click();
		Thread.sleep(3000);
		
		String text=driver.findElement(By.xpath("//h3[contains(text(),'File Uploaded!')]")).getText();
		System.out.println(text);
		driver.close();
		

	}

}
