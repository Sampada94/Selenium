package Action_Class;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Drag_and_Drop {

	public static void main(String[] args) throws InterruptedException {
	
		System.setProperty("webDriver.chrome.driver", "C:\\Users\\Hp\\Downloads\\chromedriver_win32");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
				
		driver.get("http://www.dhtmlgoodies.com/scripts/drag-drop-custom/demo-drag-drop-3.html");
		
		WebElement source=driver.findElement(By.xpath("//div[@id=\"box6\"]"));
		WebElement dest=driver.findElement(By.xpath("//div[@id=\"box106\"]"));
		
		Actions act=new Actions(driver);
		act.dragAndDrop(source,dest).build().perform();
		
		 Thread.sleep(2000);
		 driver.close();

	}

}
