package WebElement_Method;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class IsSelected {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webDriver.chrome.driver", "C:\\Users\\Hp\\Downloads\\chromedriver_win32");

		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
	
		//Creat new ac
		driver.findElement(By.xpath("//a[contains(text(),'Create new account')]")).click();
		Thread.sleep(4000);
		
		
		//Radio button - Female
		driver.findElement(By.xpath("//input[@type=\"radio\"]")).click();
		boolean button=driver.findElement(By.xpath("//input[@type=\"radio\"]")).isSelected();
		System.out.println(button);
		

		//Radio button - male
		
//		boolean B1=driver.findElement(By.xpath("//input[@type=\"radio\"][2]")).isSelected();
//		System.out.println(B1);
		
//		driver.findElement(By.xpath("//input[@type=\"radio\"][2]")).click();
//		boolean B2=driver.findElement(By.xpath("//input[@type=\"radio\"][2]")).isSelected();
//		System.out.println(B2);
		
		Thread.sleep(5000);
		driver.quit();
		
	}

}
