package Action_Class;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DoubleClick {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webDriver.chrome.driver","C:\\Users\\Hp\\Downloads\\chromedriver_win32 (3)");
	//	System.setProperty("webDriver.chrome.driver", "C:\\Users\\Hp\\Downloads\\chromedriver_win32");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
				
		driver.get("https://demo.guru99.com/test/simple_context_menu.html");
		
		WebElement Doubleclick=driver.findElement(By.xpath("//button[contains(text(),'Double-Click Me To See Alert')]"));
		
		Actions act=new Actions(driver);
		act.doubleClick(Doubleclick).build().perform();
		Thread.sleep(2000);
		driver.switchTo().alert().accept();
		
		 Thread.sleep(2000);
		 driver.close();
		

	}

}
