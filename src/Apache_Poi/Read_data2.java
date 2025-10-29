package Apache_Poi;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Read_data2 {

	public static void main(String[] args) throws IOException, InterruptedException {

		// to fetch string data from excel
		
         FileInputStream file=new FileInputStream("C:\\Users\\Hp\\Desktop\\Book1.xlsx");   // to open the file
		
         String data = WorkbookFactory.create(file).getSheet("Sheet1").getRow(1).getCell(0).getStringCellValue();
         System.out.println(data);
         FileInputStream file1=new FileInputStream("C:\\Users\\Hp\\Desktop\\Book1.xlsx");   // to open the file

 

      	XSSFWorkbook workbook = new XSSFWorkbook(file1);
        String data1 = workbook.getSheetAt(0).getRow(1).getCell(1).getStringCellValue();
        System.out.println(data1);

		
		
		System.setProperty("webDriver.chrome.driver", "C:\\Users\\Hp\\Downloads\\chromedriver_win32");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.facebook.com/");
		
		driver.findElement(By.xpath("//input[@class=\"inputtext _55r1 _6luy\"]")).sendKeys(data);
		
		driver.findElement(By.xpath("//input[@class=\"inputtext _55r1 _6luy _9npi\"]")).sendKeys(data1);
		
		driver.findElement(By.xpath("//button[@name=\"login\"]")).click();
		

		Thread.sleep(3000);
		driver.close();
		
		

	}

}
