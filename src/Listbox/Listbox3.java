package Listbox;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Listbox3 {

	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webDriver.chrome.driver", "C:\\Users\\Hp\\Downloads\\chromedriver_win32");

		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.facebook.com/");	
		driver.manage().window().maximize();
	
		//Creat new ac
		
		driver.findElement(By.xpath("//a[@class=\"_42ft _4jy0 _6lti _4jy6 _4jy2 selected _51sy\"]")).click();
		Thread.sleep(4000);
		
		
		//Firstname
		driver.findElement(By.xpath("//input[@name=\"firstname\"]")).sendKeys("Sampada");
		
		//Surname
		driver.findElement(By.xpath("//input[@name=\"lastname\"]")).sendKeys("Ghadashi");	
		
		//Mobile number
		driver.findElement(By.xpath("//input[@name=\"reg_email__\"]")).sendKeys("8828");
		
		//password
		driver.findElement(By.xpath("//input[@data-type=\"password\"]")).sendKeys("12345");		
		
		WebElement Day = driver.findElement(By.xpath("//select[@name=\"birthday_day\"]"));  // xpath are stored in webelement 
		WebElement Month=driver.findElement(By.xpath("//select[@name=\"birthday_month\"]"));
		WebElement Year=driver.findElement(By.xpath("//select[@name=\"birthday_year\"]"));
		
		String DOB = "13/Mar/2015";
		
		// by using string split method 
		String Date[]=DOB.split("/");
		//date[0]=13
		//date[1]=Mar
		//date[2]=2015
		
		// static method(2 argument method) - direct caliing = methodname( element,string text)
		Listbox(Day,Date[0]); //13
		Listbox(Month,Date[1]); //Mar
		Listbox(Year,Date[2]); // 2015
		
//    	Listbox(Day,"8");
//		Listbox(Month,"12");
//		Listbox(Year,"1995");
		
		

	}
	public static void Listbox(WebElement element,String Text) {
		
		Select select1=new Select(element);
		select1.selectByVisibleText(Text);
		
	}

}
