package Assignement_10_6;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DOB {

	static WebDriver driver;
	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webDriver.chrome.driver", "C:\\Users\\Hp\\Downloads\\chromedriver_win32");

		 driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demo.automationtesting.in/Register.html");	
		
		Thread.sleep(3000);
		
		//First name
		driver.findElement(By.xpath("//input[@placeholder=\"First Name\"]")).sendKeys("Sampada");
		
		//last name
		driver.findElement(By.xpath("//input[@placeholder=\"Last Name\"]")).sendKeys("Ghadashi");
		
		//address
		driver.findElement(By.xpath("//textarea[@ng-model=\"Adress\"]")).sendKeys("A/p Ratnagiri");
		
		//email
		driver.findElement(By.xpath("//input[@ng-model=\"EmailAdress\"]")).sendKeys("Sampada@gmail.com");
		
		//Phone no
		driver.findElement(By.xpath("//input[@ng-model=\"Phone\"]")).sendKeys("9354678");
		
		// gender
		driver.findElement(By.xpath("//input[@value=\"FeMale\"]")).click();
		boolean button=driver.findElement(By.xpath("//input[@value=\"FeMale\"]")).isSelected();
		System.out.println(button);
		
		//hobbies
		driver.findElement(By.xpath("//input[@id=\"checkbox1\"]")).click();
		boolean button1=driver.findElement(By.xpath("//input[@id=\"checkbox1\"]")).isSelected();
		System.out.println(button1);
		
		driver.findElement(By.xpath("//input[@id=\"checkbox2\"]")).click();
		boolean button2=driver.findElement(By.xpath("//input[@id=\"checkbox2\"]")).isSelected();
		System.out.println(button2);
		
		Thread.sleep(3000);
		
		//DOB
		
		String Year="//select[@placeholder=\"Year\"]//option";
		String Month="//select[@placeholder=\"Month\"]//option";
		String Day="//select[@id=\"daybox\"]//option";
		
		String DOB="1923/June/8";
		String date[]=DOB.split("/");
		
		SelectDropdown(Year,date[0]);
		SelectDropdown(Month,date[1]);
		SelectDropdown(Day,date[2]);
		
		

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
