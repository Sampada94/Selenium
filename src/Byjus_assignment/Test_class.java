package Byjus_assignment;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Test_class {

	public static void main(String[] args) {
		
		 System.setProperty("webDriver.chrome.driver", "C:\\Users\\Hp\\Downloads\\chromedriver_win32");

			
			WebDriver driver = new ChromeDriver();
			driver.manage().window().maximize();
	//		driver.manage().timeouts().implicitlyWait(20,TimeUnit.SECONDS);
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			driver.get("https://byjus.com/learn/profile");
			
			Portal_login PL=new Portal_login(driver);
			PL.MOB1("8828980619");
			PL.FULLNAME("Sampada");
			PL.MOBILENO("8828980619");
			PL.BIRTH("24/12/1994");
			PL.GENDER("Female");
			PL.CITY("Ratnagiri");
			
			
			
			
			driver.close();
			


	}

}
