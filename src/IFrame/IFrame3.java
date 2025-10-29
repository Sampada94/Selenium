package IFrame;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class IFrame3 {

	public static void main(String[] args) throws InterruptedException {
	
	//	System.setProperty("webDriver.chrome.driver", "C:\\Users\\Hp\\Downloads\\chromedriver_win32");
		System.setProperty("webDriver.chrome.driver","\"C:\\chromedriver-win32\"");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demo.automationtesting.in/Frames.html");
		
		driver.findElement(By.xpath("//a[text()=\"Iframe with in an Iframe\"]")).click();
		
		WebElement Outerframe=driver.findElement(By.xpath("//div[@id=\"Multiple\"]//iframe"));
		
		driver.switchTo().frame(Outerframe);
		
		String text=driver.findElement(By.xpath("//h5[text()=\"Nested iFrames\"]")).getText();
		System.out.println(text);
		WebElement Innerframe=driver.findElement(By.xpath("/html/body/section/div/div/iframe"));
	//	WebElement Innerframe=driver.findElement(By.xpath("//div[@class=\"container iframes-page-container\"]//div//iframe"));

		driver.switchTo().frame(Innerframe);
		
		driver.findElement(By.xpath("//input[@type=\"text\"]")).sendKeys("Sampada");
		
		driver.switchTo().defaultContent();
		
		driver.findElement(By.xpath("//a[@href=\"Index.html\"]")).click();
		
		Thread.sleep(3000);
		
		driver.close();
		
	}

}
