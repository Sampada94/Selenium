package Practice_1_june;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Webelement_method {

	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webDriver.chrome.driver", "C:\\Users\\Hp\\Downloads\\chromedriver_win32");

		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.facebook.com/");	
		driver.manage().window().maximize();
		
		//1 sendKeys("")
		driver.findElement(By.xpath("//input[@name=\"email\"]")).sendKeys("Sampada@gmail.com");
		driver.findElement(By.xpath("//input[@name=\"pass\"]")).sendKeys("12345");
		//2 .click
//		driver.findElement(By.xpath("//button[@class=\"_42ft _4jy0 _6lth _4jy6 _4jy1 selected _51sy\"]")).click();
		Thread.sleep(5000);
		//3. clear
		driver.findElement(By.xpath("//input[@name=\"email\"]")).clear();
		
		driver.findElement(By.xpath("//input[@name=\"pass\"]")).clear();
		Thread.sleep(5000);
		WebElement button = driver.findElement(By.xpath("//input[@name=\"email\"]"));
		WebElement button1 = driver.findElement(By.xpath("//input[@name=\"pass\"]"));
		button.sendKeys("Akshay");
		Thread.sleep(2000);
		button.clear();
		button1.sendKeys("98745");
		Thread.sleep(2000);
		button1.clear();
		
		
		// 4 get text()

		String Expected_text="Forgotten password?";
		String Actual_text=driver.findElement(By.xpath("//a[text()=\"Forgotten password?\"]")).getText();
		
		if(Expected_text.equals(Actual_text)) {
			System.out.println("Correct text");
		}
		else {
			System.out.println("Incorrected text");
			
		}
		
		//5 isSelected
		
//		driver.findElement(By.xpath("//a[@class=\"_42ft _4jy0 _6lti _4jy6 _4jy2 selected _51sy\"]")).click();
//		Thread.sleep(4000);
//		driver.findElement(By.xpath("//input[@type=\"radio\"]")).click();
//		boolean B1 = driver.findElement(By.xpath("//input[@type=\"radio\"]")).isSelected();
//		System.out.println(B1);
		
		//6 isEnabled
		driver.findElement(By.xpath("//input[@name=\"email\"]")).sendKeys("Sampada@gmail.com");
		driver.findElement(By.xpath("//input[@name=\"pass\"]")).sendKeys("12345");
		boolean B2=driver.findElement(By.xpath("//button[@class=\"_42ft _4jy0 _6lth _4jy6 _4jy1 selected _51sy\"]")).isEnabled();
		System.out.println(B2);
		
		//7 isDisplayed
		boolean B3 = driver.findElement(By.xpath("//input[@name=\"email\"]")).isDisplayed();
		System.out.println(B3);
		
		Thread.sleep(2000);
		driver.close();
		
		
		

	}

}
