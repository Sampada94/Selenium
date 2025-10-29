package windowhandle;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Windowhandle1 {

	public static void main(String[] args) throws InterruptedException {
		
		// getWindowHandle menthod = we can get the ID of browser window 
		System.setProperty("webDriver.chrome.driver", "C:\\Users\\Hp\\Downloads\\chromedriver_win32");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
				
		driver.get("https://hrm.flourisense.in/web/index.php/auth/login");
		
		String WindowID=driver.getWindowHandle();
		System.out.println(WindowID);  //67FE5E05F1CB85AB2903F4F1557C156F(Every tym change )
		
		Thread.sleep(3000);
		driver.close();
		

	}

}
