package Listbox;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Listbox4 {

	public static void main(String[] args) throws InterruptedException {
	
		System.setProperty("webDriver.chrome.driver", "C:\\Users\\Hp\\Downloads\\chromedriver_win32");

		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.facebook.com/");	
		driver.manage().window().maximize();
	
		//Creat new ac
		
		driver.findElement(By.xpath("//a[@class=\"_42ft _4jy0 _6lti _4jy6 _4jy2 selected _51sy\"]")).click();
		Thread.sleep(4000);
		
		//First Name
		driver.findElement(By.xpath("//input[@name=\"firstname\"]")).sendKeys("Saavi");
		
		//Last Name
		driver.findElement(By.xpath("//input[@name=\"lastname\"]")).sendKeys("Radhe");
		
		//Mobile number
		driver.findElement(By.xpath("//input[@name=\"reg_email__\"]")).sendKeys("12345");
		
		//Password
		driver.findElement(By.xpath("//input[@data-type=\"password\"]")).sendKeys("98745");
		
		WebElement Day=driver.findElement(By.id("day"));
		WebElement Month=driver.findElement(By.id("month"));
		WebElement Year=driver.findElement(By.id("year"));
		
		// step 1 = to get total no of size of list
		
		Select S1=new Select(Day);
		List<WebElement>ListDay=S1.getOptions();
		
		System.out.println("Total Days: "+ListDay.size());  //31
		
		//step 2 = Print all values
		//1      1<31 2  24
		for(int i=0;i<ListDay.size();i++) {
			
			String DayValues =ListDay.get(i).getText(); //1
			System.out.println(DayValues); //1 2  24
			
			// step 3 = to select specific value from all dayvalues
			if(DayValues.equals("24")) {  //1==24 =f  2==24  24.24  =true
				ListDay.get(i).click();
				
			}
			
			
			
		}
		System.out.println("*************************************");
		
		// step 1= month
		Select S2=new Select(Month);
	List<WebElement>ListMonth=S2.getOptions();
	System.out.println("Total Month size : "+ListMonth.size());
	
	// step 2
	for(int j =0;j<ListMonth.size();j++) {
		String MonthValue=ListMonth.get(j).getText();
		System.out.println(MonthValue);
		
		if(MonthValue.equals("Dec")) {
			ListMonth.get(j).click();
			
		}
		
	}
	System.out.println("*************************************");
	// Year
	
	Select S3=new Select(Year);
	List<WebElement>ListYear=S3.getOptions();
	
	System.out.println("Total Year Size:"+ListYear.size());
	
	for(int k=0;k<ListYear.size();k++) {
		String YearValues=ListYear.get(k).getText();
		System.out.println(YearValues);
		if(YearValues.equals("2000")) {
			ListYear.get(k).click();
			
		}
	}
	}

}
