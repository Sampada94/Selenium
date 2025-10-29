package Webdriver_method;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Nevigate_method {

	public static void main(String[] args) throws InterruptedException {
		
		// navigate method = used to open the method forword ,backword
		
		System.setProperty("webDriver.chrome.driver", "C:\\Users\\Hp\\Downloads\\chromedriver_win32");
		
		WebDriver driver = new ChromeDriver();
		
		 Thread.sleep(5000);
		 
		driver.manage().window().maximize();
		
		driver.navigate().to("https://www.flipkart.com/");
		
		Thread.sleep(5000);
		
		String title =driver.getTitle();
		
		System.out.println(title);
		
		driver.navigate().to("https://www.flipkart.com/televisions/~cs-0hb2nbuaq2/pr?sid=ckf%2Cczl&collection-tab-name=4K+UHD+TVs&p%5B%5D=facets.availability%255B%255D%3DExclude%2BOut%2Bof%2BStock&otracker=clp_bannerads_1_1.bannerAdCard.BANNERADS_ss_tvs-and-appliances-new-clp-store_3K6VLLQ2FM9T");
		
		String title1 =driver.getTitle();
		
		System.out.println(title1);
		
		driver.navigate().back();
		
		Thread.sleep(5000);
		
		
        driver.navigate().forward();
		
		Thread.sleep(5000);
		
        driver.navigate().refresh();
		
		Thread.sleep(5000);
		driver.close();
		
	}
}
