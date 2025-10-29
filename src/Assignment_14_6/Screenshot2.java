package Assignment_14_6;

import java.io.File;
import java.io.IOException;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

import net.bytebuddy.utility.RandomString;

public class Screenshot2 {

	public static void main(String[] args) throws IOException, InterruptedException {
		

		// Screenshot of "Kite to login " text only
		
		System.setProperty("webDriver.chrome.driver", "C:\\Users\\Hp\\Downloads\\chromedriver_win32");

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
	
		
		driver.get("https://kite.zerodha.com/");	
		
		WebElement LoginToKite= driver.findElement(By.xpath("//h2[text()=\"Login to Kite\"]"));
		
		File source=((TakesScreenshot)LoginToKite).getScreenshotAs(OutputType.FILE);
		
		String Random=RandomString.make(5);
		String Imagename="Kite";
		
		File Destination=new File("C:\\Users\\Hp\\eclipse-workspace\\Selenium\\Kite_screenshot\\"+Imagename+" "+Random+".jpg");
		FileHandler.copy(source, Destination);
		
		driver.close();



	}

}
