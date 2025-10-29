package Framework;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class With_Data_driven_framework {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		

		System.setProperty("webDriver.chrome.driver", "C:\\Users\\Hp\\Downloads\\chromedriver_win32");

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
//		driver.manage().timeouts().implicitlyWait(20,TimeUnit.SECONDS);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");	
		
		//username
		String Path="C:\\Users\\Hp\\eclipse-workspace\\Selenium\\with_DDF\\With_Data_driven_Framework2.xlsx";
		FileInputStream file=new FileInputStream(Path);
		String username=WorkbookFactory.create(file).getSheet("Sheet1").getRow(1).getCell(0).getStringCellValue();
		driver.findElement(By.xpath("//input[@name=\"username\"]")).sendKeys(username);
		
		//password
		FileInputStream file1=new FileInputStream(Path);
		String password=WorkbookFactory.create(file1).getSheet("Sheet1").getRow(1).getCell(1).getStringCellValue();
		driver.findElement(By.xpath("//input[@type=\"password\"]")).sendKeys(password);

		driver.findElement(By.xpath("//button[@type=\"submit\"]")).click();
		
		
		FileInputStream file2=new FileInputStream(Path);
		String name=WorkbookFactory.create(file2).getSheet("Sheet1").getRow(1).getCell(2).getStringCellValue();
		String name1=driver.findElement(By.xpath("//p[@class=\"oxd-userdropdown-name\"]")).getText();
		
		System.out.println(name);
		
		if(name1.equals(name)) {
			System.out.println("Correct username & login sucessfully");
			
		}
		else {
			System.out.println("Incorrect username & password");
		}

	}

}
