package Listbox;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Listbox6 {

	static WebDriver driver;
	
	public static void main(String[] args) throws InterruptedException {
		
		// handle listbox without select class
		
				System.setProperty("webDriver.chrome.driver", "C:\\Users\\Hp\\Downloads\\chromedriver_win32");

				 driver = new ChromeDriver();
				
				driver.get("https://www.facebook.com/");
				driver.manage().window().maximize();
				
				Thread.sleep(3000);
				
				
				driver.findElement(By.xpath("//a[@class=\"_42ft _4jy0 _6lti _4jy6 _4jy2 selected _51sy\"]")).click();
				Thread.sleep(4000);
				driver.findElement(By.xpath("//input[@name=\"firstname\"]")).sendKeys("Saavi");
				driver.findElement(By.xpath("//input[@name=\"lastname\"]")).sendKeys("Radhe");
				driver.findElement(By.xpath("//input[@name=\"reg_email__\"]")).sendKeys("12345");
				driver.findElement(By.xpath("//input[@data-type=\"password\"]")).sendKeys("98745");
				
				String Day="//select[@id=\"day\"]/option";
				String Month="//select[@id=\"month\"]/option";
				String Year="//select[@id=\"year\"]/option";
				
				String DOB="11-Mar-2000";
				String date[]=DOB.split("-");
				
				SelectDropdown(Day,date[0]);
				SelectDropdown(Month,date[1]);
				SelectDropdown(Year,date[2]);
				
				

	}
	public static void SelectDropdown(String element,String values) {
		
		List<WebElement>S1=driver.findElements(By.xpath(element));
		System.out.println(S1);
		System.out.println(S1.size());
		
		for(int i=0;i<S1.size();i++) {
			System.out.println(S1.get(i).getText());
			
			if(S1.get(i).getText().equals(values)) {
				S1.get(i).click();
				
			}
		}
		
	}

}
