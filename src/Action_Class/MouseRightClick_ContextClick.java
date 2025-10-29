package Action_Class;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseRightClick_ContextClick {

	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webDriver.chrome.driver", "C:\\Users\\Hp\\Downloads\\chromedriver_win32");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
				
		driver.get("https://swisnl.github.io/jQuery-contextMenu/demo.html");
		
		WebElement button=driver.findElement(By.xpath("//span[contains(text(),'right click me')]"));
		
		Actions act=new Actions(driver);
		
		act.contextClick(button).build().perform();
		 Thread.sleep(2000);
		 
		 driver.findElement(By.xpath("//li[@class=\"context-menu-item context-menu-icon context-menu-icon-copy\"]")).click();
	//	 driver.findElement(By.xpath("(//span[contains(text(),'Copy')])[2]")).click();
		 Thread.sleep(2000);
		 System.out.println(driver.switchTo().alert().getText());
		 
		 driver.switchTo().alert().accept();
		 Thread.sleep(2000);
		 
		 act.contextClick(button).build().perform();
		 Thread.sleep(2000);
		 
		 driver.findElement(By.xpath("//li[@class=\"context-menu-item context-menu-icon context-menu-icon-paste\"]")).click();
		 Thread.sleep(2000);
		 System.out.println(driver.switchTo().alert().getText());
		 
		 driver.switchTo().alert().accept();
		 
		 
		 Thread.sleep(2000);
		 driver.close();

	}

}
