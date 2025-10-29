package WebElement_Method;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Get_Text2 {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webDriver.chrome.driver", "C:\\Users\\Hp\\Downloads\\chromedriver_win32");
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com/");
	    String Expected_Text="Create a Page";
	   
	    String Acutal_Text=driver.findElement(By.xpath("//a [@class=\"_8esh\"]")).getText();
	
		if (Expected_Text.equals( Acutal_Text)) {
			System.out.println("Correct Text");
		}
		else {
			System.out.println("Incorrect Text");
		}
		
		
		
		Thread.sleep(5000);
		driver.close();
		

	}

}
