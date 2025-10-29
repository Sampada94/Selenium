package Popups;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class JavaScript_alert_popup4 {

	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webDriver.chrome.driver", "C:\\Users\\Hp\\Downloads\\chromedriver_win32");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://mail.rediff.com/cgi-bin/login.cgi");

		
		driver.findElement(By.xpath("//input[@name=\"login\"]")).sendKeys("Sampada");
		driver.findElement(By.xpath("//input[@title=\"Sign in\"]")).click();
		
		String ExpectedMSG="Please enter your password";
		
		Alert alert=driver.switchTo().alert();
		
		String AlertMSG=alert.getText();
		
		if(ExpectedMSG.equals(AlertMSG)) {
			System.out.println("Correct alert msg");
		}
		else {
			System.out.println("Incorrect alert msg");
		}
		Thread.sleep(3000);
		alert.accept();
		Thread.sleep(3000);
		driver.close();
		

	}

}
