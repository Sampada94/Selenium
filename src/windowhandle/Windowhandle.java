package windowhandle;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Windowhandle {

	public static void main(String[] args) throws InterruptedException {
	
		System.setProperty("webDriver.chrome.driver", "C:\\Users\\Hp\\Downloads\\chromedriver_win32");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
				
		driver.get("https://hrm.flourisense.in/web/index.php/auth/login");
		Thread.sleep(3000);
		
		driver.findElement(By.xpath("//a[contains(text(),'OrangeHRM')]")).click();
		Thread.sleep(3000);
		
		
		Set<String> WindowID=driver.getWindowHandles();
		
		//First method
		Iterator<String>IT=WindowID.iterator();
		
		String ParentwindowID=IT.next();
		String ChildwindowID=IT.next();
		
		System.out.println("Parend window ID1 :"+ParentwindowID);
		System.out.println("Child window ID1"+ChildwindowID);
		
		System.out.println();
		// Second method
		List<String>WindowList=new ArrayList(WindowID);
		
		String parent=WindowList.get(0);
		String child=WindowList.get(1);
		
		System.out.println("Parend window ID2 :"+parent);
		System.out.println("Child window ID2"+child);
		System.out.println();
		
		// How to switch selenium focus on child window
		
		driver.switchTo().window(ParentwindowID);
		System.out.println(driver.getTitle());
		
		driver.switchTo().window(ChildwindowID);
		System.out.println(driver.getTitle());
		
		driver.findElement(By.id("Form_submitForm_EmailHomePage")).sendKeys("sampada@gmail.com");
		driver.findElement(By.id("Form_submitForm_action_request")).click();
		
		driver.switchTo().window(ParentwindowID);
		
		driver.findElement(By.xpath("//input[@name=\"username\"]")).sendKeys("samapada123");
		driver.findElement(By.xpath("//input[@type=\"password\"]")).sendKeys("samapada123");
		driver.findElement(By.xpath("//button[@type=\"submit\"]")).click();

		
		
		
		Thread.sleep(3000);
		driver.quit();
	}

}
