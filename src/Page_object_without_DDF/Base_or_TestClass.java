package Page_object_without_DDF;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Base_or_TestClass {

	public static void main(String[] args) {
	
        System.setProperty("webDriver.chrome.driver", "C:\\Users\\Hp\\Downloads\\chromedriver_win32");

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
//		driver.manage().timeouts().implicitlyWait(20,TimeUnit.SECONDS);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		Login_page LP=new Login_page(driver);
		LP.GoTo();
		LP.usermail1("Admin");
		LP.password1("admin123");
		LP.login();
		
		Dashbord_page DP =new Dashbord_page(driver);
		DP.Namevalidation();
		DP.Timevalidation();
		
		
		
		driver.close();
		

	}

}
