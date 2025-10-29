package Practive_19_5;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class gettitle {

	public static void main(String[] args) {
		
		System.setProperty("webDriver.chrome.driver", "C:\\Users\\Hp\\Downloads\\chromedriver_win32");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		
		String title = driver.getTitle();
		System.out.println(title);
		
		String ExpectedTitle = "Facebook – log in or sign up";
		if(title.equals(ExpectedTitle)) {
			System.out.println("Correct title");
		}
		else {
			System.out.println("Incorrecte title");
			
		}
		driver.close();
		
	}
}
