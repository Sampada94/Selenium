package Assignement_6;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Popup {

	public static void main(String[] args) throws InterruptedException {
		
		
//		System.setProperty("webDriver.chrome.driver", "C:\\Users\\Hp\\Downloads\\chromedriver_win32");
		System.setProperty("webDriver.chrome.driver","\"C:\\chromedriver-win32\"");

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
				
		driver.get("https://www.w3schools.com/tags/tryit.asp?filename=tryhtml_link_target");
		// 1 current windowhandle
		String WindowID1=driver.getWindowHandle();
		System.out.println("First window handle ID1 : "+WindowID1);
		System.out.println("Parent window title : "+driver.getTitle());   // 1st window title =W3Schools Tryit Editor
	    System.out.println();
		//2 frame -click on Visit W3Schools.com!
	    
		driver.switchTo().frame("iframeResult");
		Thread.sleep(3000);
		driver.findElement(By.xpath("//a[contains(text(),'Visit W3Schools.com!')]")).click();
		String text=driver.findElement(By.xpath("//a[contains(text(),'Visit W3Schools.com!')]")).getText();
    	System.out.println(text);
		System.out.println();
		
		//3. all window handle & hold them in list
    	
    	String WindowID2=driver.getWindowHandle();
		System.out.println("Second window handle ID2 : "+WindowID2);
    	
		Set<String> WindowID=driver.getWindowHandles();
        List<String>WindowList=new ArrayList(WindowID);
		
		String parent=WindowList.get(0);
		String child=WindowList.get(1);
			
//		System.out.println("Parend window ID :"+parent);
//		System.out.println("Child window ID"+child);
		System.out.println();
		
		
		
		
		
        Iterator<String>IT=WindowID.iterator();
		
		String ParentwindowID=IT.next();
		String ChildwindowID=IT.next();
		
		driver.switchTo().window(ChildwindowID);
		System.out.println("Chile window title : "+driver.getTitle());  //W3Schools Online Web Tutorials
		boolean logo=driver.findElement(By.xpath("//a[@title=\"Home\"]")).isDisplayed();
		System.out.println(logo);  //true
		  Thread.sleep(3000);
		driver.switchTo().window(ParentwindowID);
		String WindowIDmain=driver.getWindowHandle();
       System.out.println("First window handle ID1 : "+WindowIDmain);
     
       String expectedText="Run ❯";
       System.out.println(expectedText);
       
       String ActualText=driver.findElement(By.xpath("//button[contains(text(),'Run ❯')]")).getText();
		if(expectedText.equals(ActualText)) {
			System.out.println("coorect text");
		}
		else {
			System.out.println("incorrect text");
		}

    	Thread.sleep(3000);
		driver.quit();
	}

}
