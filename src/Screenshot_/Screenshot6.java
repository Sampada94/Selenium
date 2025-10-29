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

public class Screenshot6 {

	public static void main(String[] args) throws IOException {
		
		System.setProperty("webDriver.chrome.driver", "C:\\Users\\Hp\\Downloads\\chromedriver_win32");

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
	//	driver.manage().timeouts().implicitlyWait(20, TimeUnit.SECONDS);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.redbus.in/");	
		
		WebElement Redbuslogo= driver.findElement(By.xpath("//img[@alt=\"redBus\"]"));
		
		File source=((TakesScreenshot)Redbuslogo).getScreenshotAs(OutputType.FILE);
		
		String Random=RandomString.make(5);
		String Imagename="RedbusLogo";
		
		File Destination=new File("C:\\Users\\Hp\\eclipse-workspace\\Selenium\\Screenshot1\\"+Imagename+" "+Random+".jpg");
		FileHandler.copy(source, Destination);
		
		driver.close();

	}

}
