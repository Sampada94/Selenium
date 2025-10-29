package Framework;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Without_Data_driven_Framework {

	public static void main(String[] args) {
		
		System.setProperty("webDriver.chrome.driver", "C:\\Users\\Hp\\Downloads\\chromedriver_win32");

		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
//		driver.manage().timeouts().implicitlyWait(20,TimeUnit.SECONDS);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");	
		
		//username
		driver.findElement(By.xpath("//input[@name=\"username\"]")).sendKeys("Admin");
		
		//Password
		driver.findElement(By.xpath("//input[@type=\"password\"]")).sendKeys("admin123");
		
		//login
		driver.findElement(By.xpath("//button[@type=\"submit\"]")).click();
		
		String username="Paul Collings";
		String name=driver.findElement(By.xpath("//p[@class=\"oxd-userdropdown-name\"]")).getText();
		System.out.println(name);
		
		if(username.equals(name)) {
			System.out.println("Correct username & login sucessfully");
			
		}
		else {
			System.out.println("Incorrect username & password");
		}
		
	}
}
