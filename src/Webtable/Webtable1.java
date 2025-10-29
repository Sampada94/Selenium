package Webtable;

import java.time.Duration;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Webtable1 {

	public static void main(String[] args) {
		
		System.setProperty("webDriver.chrome.driver", "C:\\Users\\Hp\\Downloads\\chromedriver_win32");
		WebDriver driver = new ChromeDriver();
		
	//	driver.manage().timeouts().implicitlyWait(20,TimeUnit.SECONDS);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.manage().window().maximize();	
		
		driver.get("https://www.w3schools.com/html/html_tables.asp");
		
		JavascriptExecutor Js=(JavascriptExecutor)driver;
		
		WebElement element=driver.findElement(By.xpath("//h3[contains(text(),'Example')]"));
		
	    Js.executeScript("arguments[0].scrollIntoView();",element);
	    
	    //how many rows in table 
	    //1st way
	    
	    int Row=driver.findElements(By.xpath("//table[@id=\"customers\"]/tbody/tr")).size();
	   
	    System.out.println("Total no of row--->"+Row);
	   
	   //2nd way
	   
       List<WebElement>Row1=driver.findElements(By.xpath("//table[@id=\"customers\"]/tbody/tr"));
	   
	   System.out.println("Total no of row--->"+Row1.size());
	   
	   // coloumn size
	   
	    int Col=driver.findElements(By.xpath("//table[@id=\"customers\"]/tbody/tr/th")).size();
	   
	    System.out.println("Total no of Coloumn--->"+Col);
	   
	   //Retrive the specific row & col
	   
    String data=driver.findElement(By.xpath("//table[@id=\"customers\"]/tbody/tr[4]/td[3]")).getText();
		   
	    System.out.println(data);
	    
	    // retrie all table data
	    for(int i =2;i<=Row;i++) {
	    	for(int j=1;j<=Col;j++) {
	    		String data1=driver.findElement(By.xpath("//table[@id=\"customers\"]/tbody/tr["+i+"]/td["+j+"]")).getText();
	    		System.out.print(data1+" || ");
	    	}
	    	System.out.println();
	    }
	   
	    
	    
		
	}

}
