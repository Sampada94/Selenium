package Assignement_10_6;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class language {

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
		
		// language
		driver.findElement(By.xpath("//div[@id=\"msdd\"]")).click();
		
		List<WebElement> Language=driver.findElements(By.xpath("//ul[@style=\"list-style:none;max-height: 230px;overflow: scroll;\"]//li"));
		Thread.sleep(3000);
		
		System.out.println("Total Language count: "+Language.size());
		Thread.sleep(3000);
		for(int i=0;i<Language.size();i++) {
			String L1=Language.get(i).getText();
			System.out.println(Language.get(i).getText());
			if(L1.equals("English")) {
			Language.get(i).click();
			
			}			
		}

//		Thread.sleep(4000);
		driver.findElement(By.xpath("//label[text()=\"Languages\"]")).click();

	}

}
