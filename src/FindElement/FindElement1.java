package FindElement;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FindElement1 {

	public static void main(String[] args) throws InterruptedException {
		
		// findelemnt 
		
		// 1 single element present - returen single element
		// 2 Multiple element present - returen single or first elemnet
		// 3 element not present - throw NoSuchElement exception
		// 4 Returen type - Webelement
		// 5 direct access
		
		
		System.setProperty("webDriver.chrome.driver", "C:\\Users\\Hp\\Downloads\\chromedriver_win32");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.amazon.in/");
		
		WebElement searchbox=driver.findElement(By.xpath("//input[@id=\"twotabsearchtextbox\"]"));

		searchbox.sendKeys("Samsung");
		Thread.sleep(3000);
		
		WebElement Link=driver.findElement(By.xpath("//a[@class=\"nav-a  \"]"));
		System.out.println(Link.getText()); 
		
		// Amazon miniTV - single or first elemnt display
		
		Thread.sleep(3000);
		
		//put wrong link then it will  throw NoSuch elemnt exception - //a[@class=\"nav-aaaa"

		WebElement Link1=driver.findElement(By.xpath("//a[@class=\"nav-aaaa  \"]"));
		System.out.println(Link1.getText());  // Amazon miniTV - single or first elemnt display
		Thread.sleep(3000);
		driver.quit();
		
		
	}

}
