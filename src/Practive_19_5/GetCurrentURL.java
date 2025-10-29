package Practive_19_5;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetCurrentURL {

	public static void main(String[] args) {
		
		System.setProperty("webDriver.chrome.driver", "C:\\Users\\Hp\\Downloads\\chromedriver_win32");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		
		String URL = driver.getCurrentUrl();
		System.out.println(URL);
		
		String expectedURL="https://www.facebook.com/";
		if(URL.equals(expectedURL)) {
			System.out.println("Correct URl");
		}
		else {
			System.out.println("Incorrect URL");
		}
		driver.close();
	}
}
