package Assignment_14_6;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import net.bytebuddy.utility.RandomString;

public class Screenshot3 {

	static WebDriver driver;
	
	public static void main(String[] args) throws IOException {
		
		// taking screenshot 3 times and stored it in project folder
		
		System.setProperty("webDriver.chrome.driver", "C:\\Users\\Hp\\Downloads\\chromedriver_win32");

	     driver = new ChromeDriver();
		driver.manage().window().maximize();
//		driver.manage().timeouts().implicitlyWait(20, TimeUnit.SECONDS);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://kite.zerodha.com/");	
		
	    String File="Kite";
	    
	    Screenshot3.TakeScreenshot("Demo1"+File);
	    Screenshot3.TakeScreenshot("Demo2"+File);
	    Screenshot3.TakeScreenshot("Demo3"+File);
	    
	    	
		driver.close();


	}
	public static void TakeScreenshot(String Filename) throws IOException {
		
       File source=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		
		String Random=RandomString.make(5);
	
		File Destination=new File("C:\\Users\\Hp\\eclipse-workspace\\Selenium\\Kite_screenshot\\"+Filename+" "+Random+".jpg");
		
		FileHandler.copy(source, Destination);
	}
	}


