package Screenshot_;

import java.io.File;
import java.io.IOException;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

import net.bytebuddy.utility.RandomString;

public class Screenshot2 {

	public static void main(String[] args) throws IOException, InterruptedException {
		
		// Save no. of screenshot in one folder
		
//		System.setProperty("webDriver.chrome.driver", "C:\\Users\\Hp\\Downloads\\chromedriver_win32");

		System.setProperty("webDriver.chrome.driver","\"C:\\chromedriver-win32\"");
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.facebook.com/");	
		driver.manage().window().maximize();
		Thread.sleep(5000);
		
		
		
		File source=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		
		String Random=RandomString.make(5);
		String Imagename="Facebook";
		
		File Destination=new File("C:\\Users\\Hp\\Desktop\\Screenshot\\"+Imagename+" "+Random+".jpg");
		FileHandler.copy(source, Destination);
		
		driver.close();
		

	}

}
