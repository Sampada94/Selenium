package Assignement_10_6;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Listbox_Testing {

	public static void main(String[] args) throws InterruptedException {

		System.setProperty("webDriver.chrome.driver", "C:\\Users\\Hp\\Downloads\\chromedriver_win32");

		WebDriver driver = new ChromeDriver();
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
		// Skills
		
		
		driver.findElement(By.id("Skills")).click();
		List<WebElement>Skills=driver.findElements(By.xpath("//select[@id=\"Skills\"]//option"));
			
		
		System.out.println("Total Skills count: "+Skills.size());
		
		for(int j=0;j<Skills.size();j++) {
			String S1=Skills.get(j).getText();
			System.out.println(Skills.get(j).getText());
			
			if(Skills.get(j).getText().equals("Java")) {
				Skills.get(j).click();
			}
		}
		
		driver.findElement(By.xpath("//label[text()=\"Skills\"]")).click();
		Thread.sleep(2000);
		
		
	}
}
	

