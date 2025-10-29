package Action_Class;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Keyboard_actions {

	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webDriver.chrome.driver", "C:\\Users\\Hp\\Downloads\\chromedriver_win32");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
	//	driver.manage().timeouts().implicitlyWait(120,TimeUnit.SECONDS);	
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.facebook.com/");
		
		WebElement Username =driver.findElement(By.xpath("//input[@id=\"email\"]"));
		WebElement Password =driver.findElement(By.xpath("//input[@id=\"pass\"]"));
		
		 Thread.sleep(2000);
		 
	 Username.sendKeys("Sampada123");
		 
		Actions act=new Actions(driver);
		
		//CTRL+A
		act.keyDown(Keys.CONTROL);
		act.sendKeys("a");
		act.keyUp(Keys.CONTROL);
		act.build().perform();
		
		//CTRL+C
		act.keyDown(Keys.CONTROL);
		act.sendKeys("c");
		act.keyUp(Keys.CONTROL);
		act.build().perform();
		
		//Tab
		act.keyDown(Keys.TAB);
		act.build().perform();
		
		//CTRL+V
		act.keyDown(Keys.CONTROL);
		act.sendKeys("v");
		act.keyUp(Keys.CONTROL);
		act.build().perform();
		
		//compare text
		if(Username.getAttribute("value").equals(Password.getAttribute("value"))) {
			System.out.println("Correct copied");
		}
		else {
			System.out.println("Incorrect copied");
		}
		 Thread.sleep(2000);
//		 driver.close();

	}

}
