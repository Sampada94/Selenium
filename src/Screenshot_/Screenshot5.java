package Screenshot_;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

import net.bytebuddy.utility.RandomString;

public class Screenshot5 {

	static WebDriver driver;
	
	public static void main(String[] args) throws IOException {
		
		// if we want to stored screen multiple time in once then we used method
		
		System.setProperty("webDriver.chrome.driver", "C:\\Users\\Hp\\Downloads\\chromedriver_win32");

	     driver = new ChromeDriver();
		driver.manage().window().maximize();
	//	driver.manage().timeouts().implicitlyWait(20, TimeUnit.SECONDS);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.redbus.in/");	
		
	    String File="Redbus";
	    
	    Screenshot5.TakeScreenshot("Demo0"+File);
	    Screenshot5.TakeScreenshot("Demo1"+File);
	    Screenshot5.TakeScreenshot("Demo2"+File);
	    
	    	
		driver.close();


	}
	public static void TakeScreenshot(String Filename) throws IOException {
		
        File source=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		String Random=RandomString.make(5);
	
		File Destination=new File("C:\\Users\\Hp\\eclipse-workspace\\Selenium\\Screenshot1\\"+Filename+" "+Random+".jpg");
		
		FileHandler.copy(source, Destination);
	}

}
