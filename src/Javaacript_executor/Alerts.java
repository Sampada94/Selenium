package Javaacript_executor;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Alerts {

	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webDriver.chrome.driver", "C:\\Users\\Hp\\Downloads\\chromedriver_win32");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();	
		
		driver.get("https://www.amazon.in/");
		
		WebElement Account=driver.findElement(By.xpath("//span[contains(text(),'Account & Lists')]"));

		Actions act=new Actions(driver);
		
		act.moveToElement(Account).build().perform();
		
		driver.findElement(By.xpath("//span[contains(text(),'Sign in') and @class=\"nav-action-inner\"][1]")).click();
		
		driver.findElement(By.xpath("//input[@type=\"email\"]")).sendKeys("Sampada@gmail.com");

		driver.findElement(By.xpath("//input[@id=\"continue\"]")).click();
		
		driver.findElement(By.xpath("//input[@type=\"password\"]")).sendKeys("Sampada123");
		
		driver.findElement(By.xpath("//input[@id=\"signInSubmit\"]")).click();
		
		Thread.sleep(3000);
		
//		boolean text=driver.findElement(By.xpath("")).isDisplayed();
//		System.out.println(text);
		
	
		Alerts.GenerateAlerts(driver,"There is an problem with password");
		
		Thread.sleep(3000);
		
		driver.switchTo().alert().accept();
		
		Thread.sleep(4000);
		driver.close();
		
		
	}
	public static void GenerateAlerts(WebDriver driver,String message) {
		
		JavascriptExecutor Js=(JavascriptExecutor)driver;
		
		Js.executeScript("window.scrollBy(0,5000)","");
		Js.executeScript("alert('"+message+"')");
		
		

	}

}
