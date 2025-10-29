package Assignement_10_6;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Listbox {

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

		driver.findElement(By.xpath("//label[text()=\"Languages\"]")).click();

		Thread.sleep(5000);
		// Skills
		driver.findElement(By.id("Skills")).click();
		List<WebElement>Skills=driver.findElements(By.xpath("//select[@id=\"Skills\"]//option"));
//		List<WebElement>Skills=driver.findElements(By.xpath("//div[@class=\"col-md-4 col-xs-4 col-sm-4\"]//option"));
			
		
		System.out.println("Total Skills count: "+Skills.size());
		
		for(int j=0;j<Skills.size();j++) {
			String S1=Skills.get(j).getText();
			System.out.println(Skills.get(j).getText());
			if(Skills.get(j).getText().equals("Java")) {
				Skills.get(j).click();
			}
		}
		
		driver.findElement(By.xpath("//label[text()=\"Skills\"]")).click();
		
		//country
//				driver.findElement(By.xpath("//span[@class=\"select2-selection select2-selection--single\"]")).click();
	//			Thread.sleep(3000);
//<WebElement>Country=driver.findElements(By.xpath("//ul[@class=\"select2-results__options\"]//li"));
	//			Thread.sleep(3000);	
				
//				System.out.println("Total country count: "+Country.size());
//				Thread.sleep(3000);	
//				for(int k=0;k<Country.size();k++) {
//					String S1=Country.get(k).getText();
//					System.out.println(Country.get(k).getText());
					
///					if(Country.get(k).getText().equals("India")) {
//						Country.get(k).click();
//					}
//				}
//				driver.findElement(By.xpath("//label[text()=\"Select Country :\"]")).click();
		
				
				Thread.sleep(2000);
				
				//DOB
				
				String Year="//select[@placeholder=\"Year\"]//option";
				String Month="//select[@placeholder=\"Month\"]//option";
				String Day="//select[@id=\"daybox\"]//option";
				Thread.sleep(3000);	
				String DOB="1923/June/8";
				String date[]=DOB.split("/");
				
				SelectDropdown(Year,date[0]);
				SelectDropdown(Month,date[1]);
				SelectDropdown(Day,date[2]);
				
				Thread.sleep(5000);
			 driver.close();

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
	


