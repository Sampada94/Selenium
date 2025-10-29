package Listbox;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Listbox2 {

public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webDriver.chrome.driver", "C:\\Users\\Hp\\Downloads\\chromedriver_win32");

		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.facebook.com/");	
		driver.manage().window().maximize();
	
		//Creat new ac
		
		driver.findElement(By.xpath("//a[contains(text(),'Create new account')]")).click();
		Thread.sleep(4000);
		
		//first name
		driver.findElement(By.xpath("//input[@class=\"inputtext _58mg _5dba _2ph-\"]")).sendKeys("Arjun");
				
		//surname
		driver.findElement(By.xpath("//input[@name=\"lastname\"]")).sendKeys("Ghadashi");
				
		//mobile no
		driver.findElement(By.xpath("//input[@name=\"reg_email__\"]")).sendKeys("74569");
				
		//New password
		driver.findElement(By.xpath("//input[@data-type=\"password\"]")).sendKeys("12345");
		
		//Step 1 = Identify the listbox which need to be handle & stored it in ref variable.
		
		WebElement Day =driver.findElement(By.id("day"));   //by.id("day")
		WebElement Month =driver.findElement(By.id("month"));
		WebElement Year =driver.findElement(By.id("year"));
		
		//STep 2 = Creat as an object of select class which accept webbased argument 
		// In the select class all the functions are nonstatic so we have to create an object of select class.
		
		Select select1=new Select(Day);
    	Select select2=new Select(Month);
		Select select3=new Select(Year);
		
		// Step 3 = used select class method to select the option
		// 1.SelectByVisibleText(String Text)
		
//		select1.selectByVisibleText("8");  //day
//		select2.selectByVisibleText("Dec");
//		select3.selectByVisibleText("2000");
		
		//2 selectByValue(String value)
		 
		select1.selectByValue("14");
		select2.selectByValue("7");
		select3.selectByValue("1994");
		
		//3 selectByIndex(int index)
		
		select1.selectByIndex(5);
		select2.selectByIndex(3);
		select3.selectByIndex(5);  
		
		
		
		
		
		Thread.sleep(4000);
		driver.quit();
		
		
		
		
		
}
}