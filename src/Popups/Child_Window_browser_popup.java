package Popups;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Child_Window_browser_popup {

	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webDriver.chrome.driver", "C:\\Users\\Hp\\Downloads\\chromedriver_win32");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
				
		driver.get("https://demo.automationtesting.in/Windows.html");
		
		driver.findElement(By.xpath("//a[contains(text(),'Open New Seperate Windows')]")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//button[@onclick=\"newwindow()\"]")).click();
		
		String ParentWindow=driver.getWindowHandle();
		System.out.println(ParentWindow);
		
		Set<String>ChildWindow=driver.getWindowHandles();
		
		for(String C1:ChildWindow ) {
			if(ParentWindow.equalsIgnoreCase(C1)) {
				driver.switchTo().window(C1);
				
				String text = driver.findElement(By.xpath("//h1[contains(text(),'Selenium automates browsers.')]")).getText();
				System.out.println(text);
				
				
				driver.close();
				
				
			}
		}
		Thread.sleep(2000);
		driver.switchTo().window(ParentWindow);
		String text1 = driver.findElement(By.xpath("//h1[contains(text(),'Automation Demo Site ')]")).getText();
		System.out.println(text1);
		
		Thread.sleep(2000);
		driver.close();
		

	}

}
