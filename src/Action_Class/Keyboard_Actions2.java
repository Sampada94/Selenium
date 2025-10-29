package Action_Class;

import java.time.Duration;
import java.util.concurrent.TimeUnit;


import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Keyboard_Actions2 {

	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webDriver.chrome.driver", "C:\\Users\\Hp\\Downloads\\chromedriver_win32");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
//		driver.manage().timeouts().implicitlyWait(120,TimeUnit.SECONDS);	
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://the-internet.herokuapp.com/key_presses?");
		
		Actions act=new Actions(driver);
		
		act.sendKeys(Keys.BACK_SPACE).build().perform();
		String text=driver.findElement(By.xpath("//p[@id=\"result\"]")).getText();
		System.out.println(text);
//		System.out.println(driver.findElement(By.xpath("//p[@id="result"]")).getText());
		
		Thread.sleep(2000);
		
		act.sendKeys(Keys.ESCAPE).build().perform();
		String text1=driver.findElement(By.xpath("//p[@id=\"result\"]")).getText();
		System.out.println(text1);
//		System.out.println(driver.findElement(By.xpath("//p[@id="result"]")).getText());
		
		Thread.sleep(2000);
		
		act.sendKeys(Keys.SHIFT).build().perform();
		String text2=driver.findElement(By.xpath("//p[@id=\"result\"]")).getText();
		System.out.println(text2);
//		System.out.println(driver.findElement(By.xpath("//p[@id="result"]")).getText());
		
		
		Thread.sleep(2000);
		driver.close();
		

	}

}
