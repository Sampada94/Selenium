package Action_Class;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseOver {

	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webDriver.chrome.driver", "C:\\Users\\Hp\\Downloads\\chromedriver_win32");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
				
		driver.get("https://www.amazon.in/");
		
		WebElement Account =driver.findElement(By.xpath("//span[contains(text(),'Account & Lists')]"));
		
		Actions act=new Actions(driver);
		act.moveToElement(Account).build().perform();
		
		driver.findElement(By.xpath("//span[contains(text(),'Sign in')and @class=\"nav-action-inner\"]")).click();
      
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@type=\"email\"]")).sendKeys("Sampada@gmail.com");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@id=\"continue\"]")).click();
		
		driver.findElement(By.xpath("//input[@type=\"password\"]")).sendKeys("12345");
		
		driver.findElement(By.xpath("//input[@id=\"signInSubmit\"]")).click();
		
//         Thread.sleep(2000);
		
	//	boolean text=driver.findElement(By.xpath("//span[contains(text(),'Account & Lists')]")).isDisplayed();
	//	System.out.println(text);
		
		Thread.sleep(3000);
		driver.close();
		

	}

}
