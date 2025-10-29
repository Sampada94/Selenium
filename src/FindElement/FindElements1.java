package FindElement;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FindElements1 {

	public static void main(String[] args) throws InterruptedException {
		
		// findElements
		
		//1 single element - returen single elemnet
		//2 Multiple element- return all element
		//3 returen type- list of webelement
		//4 element not present - throe zero value . not thoe exception
		//5 access- by for loop,each for loop,literal

		System.setProperty("webDriver.chrome.driver", "C:\\Users\\Hp\\Downloads\\chromedriver_win32");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.amazon.in/");
		
		List<WebElement>Searchbox =driver.findElements(By.xpath("//input[@id=\"twotabsearchtextbox\"]"));
		driver.findElements(By.xpath("//input[@id=\"twotabsearchtextbox\"]"));

		List<WebElement>Link=driver.findElements(By.xpath("//a[@class=\"nav-a  \"]"));
		System.out.println(Link.size());
	
		for(WebElement ele:Link) {
			System.out.println(ele.getText());
			
		}
		Thread.sleep(3000);
		
		//put wrong link then it will throgh zero value not throw exception - //a[@class=\"nav-aaaa"
		
//		List<WebElement>Link1=driver.findElements(By.xpath("//a[@class=\"nav-aaaa  \"]"));  
	//	System.out.println(Link1.size());
		
//		Thread.sleep(3000);
		
		driver.close();
		
	}

}
