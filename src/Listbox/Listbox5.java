package Listbox;

import java.time.Duration;
import java.util.List;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Listbox5 {

	public static void main(String[] args) throws InterruptedException {
		

		// handle listbox without select class
		
		System.setProperty("webDriver.chrome.driver", "C:\\Users\\Hp\\Downloads\\chromedriver_win32");

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
	//	driver.manage().timeouts().implicitlyWait(20, TimeUnit.SECONDS);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.redbus.in/");
		
		Thread.sleep(3000);
		
		driver.findElement(By.xpath("//input[@id=\"src\"]")).sendKeys("Pune");
//		
		
	List<WebElement>Source=driver.findElements(By.xpath("//text[@class=\"placeHolderMainText\"]"));
	Thread.sleep(3000);
	System.out.println("Total count: "+Source.size());
	Thread.sleep(3000);
	for(int i=0;i<Source.size();i++) {
		System.out.println(Source.get(i).getText());
		
		
		if(Source.get(i).getText().equals("warje")) {
			Thread.sleep(3000);
			Source.get(i).click();
			break;
			
			
		}
	}
	
	System.out.println("***********************");
	
	driver.findElement(By.xpath("//input[@id=\"dest\"]")).sendKeys("Mumbai");
	Thread.sleep(3000);
	
	List<WebElement>Dest=driver.findElements(By.xpath("//text[@class=\"placeHolderMainText\"]"));
	Thread.sleep(3000);
	System.out.println("Total count: "+Dest.size());
	Thread.sleep(3000);
	for(int i=0;i<Dest.size();i++) {
		System.out.println(Dest.get(i).getText());
		
		if(Dest.get(i).getText().equals("Vashi")) {
			Thread.sleep(3000);
			Dest.get(i).click();
			break;
			
			
		}
	}
		

	}

}
