package Multiple_link;

import java.util.List;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleLinks {

	public static void main(String[] args) {
		
		System.setProperty("webDriver.chrome.driver", "C:\\Users\\Hp\\Downloads\\chromedriver_win32");
	   
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();	
		
		driver.get("https://www.amazon.in/");
		
		List<WebElement>Links=driver.findElements(By.tagName("a"));

		System.out.println("Number of links-->"+Links.size());
		
		for(WebElement link:Links) {
			System.out.println(link.getText());
			System.out.println(link.getAttribute("href"));
		}
		driver.close();
		
	}

}
