package Locator;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CSS_selector {

	public static void main(String[] args) {
		

		System.setProperty("webDriver.chrome.driver", "C:\\Users\\Hp\\Downloads\\chromedriver_win32");

		WebDriver driver = new ChromeDriver();
		
//		driver.get("https://app.hubspot.com/login");	
		driver.manage().window().maximize();
		
		// 1. #ID
	//	driver.findElement(By.cssSelector("#username")).sendKeys("Sampada94@gmailcom");
	//	driver.findElement(By.cssSelector("#password")).sendKeys("12345");
	//	driver.findElement(By.cssSelector("#loginBtn")).click();

		
		//2. Tagname#ID
//		driver.findElement(By.cssSelector("input#username")).sendKeys("Sampada94@gmailcom");
//		driver.findElement(By.cssSelector("input#password")).sendKeys("12345");
//		driver.findElement(By.cssSelector("button#loginBtn")).click();
		
		//3. name
		driver.get("https://www.facebook.com/");	
		/*		driver.findElement(By.cssSelector("[name=email]")).sendKeys("Sampada94@gmailcom");
		driver.findElement(By.cssSelector("[name=pass]")).sendKeys("12345");
		
		//4 tagname[attribute name="attribute valu"]  
		driver.findElement(By.cssSelector("input[name=email]")).sendKeys("Sampada94@gmailcom");
		driver.findElement(By.cssSelector("input[name=pass]")).sendKeys("12345");
*/		
		//5 tagname.inputText[attribute name="attribute valu"]
		driver.findElement(By.cssSelector("input.inputtext[data-testid=\"royal_email\"]")).sendKeys("Sampada94@gmailcom");
		driver.findElement(By.cssSelector("input.inputtex[data-testid=\"royal_pass\"]")).sendKeys("12345");
		
		
		
		

	}

}
