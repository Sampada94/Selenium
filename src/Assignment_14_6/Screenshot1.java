package Assignment_14_6;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

import net.bytebuddy.utility.RandomString;

public class Screenshot1 {

	public static void main(String[] args) throws IOException, InterruptedException {
		
		// take screenshot entire page & stored it on the desktop 
		
		System.setProperty("webDriver.chrome.driver", "C:\\Users\\Hp\\Downloads\\chromedriver_win32");

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://kite.zerodha.com/");	
		
		File source=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		
		String Random=RandomString.make(5);
		String Imagename="Kite";
		
		File Destination=new File("C:\\Users\\Hp\\Desktop\\Screenshot\\"+Imagename+" "+Random+".jpg");
		FileHandler.copy(source, Destination);
		
		driver.close();


	}

}
