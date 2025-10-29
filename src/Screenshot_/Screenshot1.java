package Screenshot_;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class Screenshot1 {

	public static void main(String[] args) throws IOException, InterruptedException {
		
		System.setProperty("webDriver.chrome.driver", "C:\\Users\\Hp\\Downloads\\chromedriver_win32");

			WebDriver driver = new ChromeDriver();
		
			driver.get("https://www.redbus.in/");	
			driver.manage().window().maximize();
			
			// 1. to take screenshot using selenium webdriver we need to type cast driver object into TakeScreenShot interface
			
			// getScreenshotAs method present in TakeScreenshot interface
			
			// return type of getScreenshot is File
			
			//2 need to call the function ie use getScreenshotAs method and pass the argument ie OutputType.FILE
			File source=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
			
			//3 when the above statement execute it will take screenshot but screenshot available in local memory
			
			File Destination=new File("C:\\Users\\Hp\\Desktop\\Screenshot\\screenshot.jpg");
			//"C:\Users\Hp\Desktop\Screenshot\\sample1.jpg"
			// Filehandler is a class
			// copy method present in Filehandler class
			
			//4 to stored ss in local driver we need to call copy method 
			// so this function accept 2 arguments ie source & destination
			
			
			FileHandler.copy(source, Destination);
			Thread.sleep(2000);
			driver.close();
	}

}
