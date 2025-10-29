package MapInterface;

import java.time.Duration;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Hashmap {

	
	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webDriver.chrome.driver", "C:\\Users\\Hp\\Downloads\\chromedriver_win32");

		WebDriver driver=new ChromeDriver();
//		driver.manage().timeouts().implicitlyWait(20, TimeUnit.SECONDS)	;
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.manage().window().maximize();
		
		driver.get("https://www.facebook.com/");
		
		String name=Hashmap.Logindata().get("D");
		String arr[]=name.split(":");
		
		driver.findElement(By.xpath("//input[@name=\"email\"]")).sendKeys(arr[0]);   // arr[0]=Sampada  
		driver.findElement(By.xpath("//input[@name=\"pass\"]")).sendKeys(arr[1]);   //arr[1]Sampada123
		driver.findElement(By.xpath("//button[@name=\"login\"]")).click();
		System.out.println(driver.getTitle());
		
		String Act_Title=driver.getTitle();
		String Exp_Title="Log in to Facebook";
		
		if(Act_Title.equals(Exp_Title)) {
			System.out.println("Correct Title");
		}
		else {
			System.out.println("Incorrect Title");
		}
		Thread.sleep(3000);
		
		driver.close();
		
		
	}
	public static HashMap<String,String>Logindata(){
		HashMap<String,String>HM=new HashMap<String,String>();
		HM.put("A", "Sampada:Sampada123");
		HM.put("B", "Niyati:Niyati123");
		HM.put("C", "Aditi:Aditi123");
		HM.put("D", "Divya:Divy123"); 
		HM.put("E", "ManaviL:Manavi123");
		
		return HM;
		
	}
}
