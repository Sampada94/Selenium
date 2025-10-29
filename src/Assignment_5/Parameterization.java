package Assignment_5;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Parameterization {

	public static void main(String[] args) throws EncryptedDocumentException, IOException, InterruptedException {
		
		FileInputStream file=new FileInputStream("C:\\Users\\Hp\\eclipse-workspace\\Selenium\\Employee\\Employee.xlsx");   // to open the file
		
		// print HR manager value from excel sheet
		
        String data = WorkbookFactory.create(file).getSheet("Sheet1").getRow(3).getCell(3).getStringCellValue();
        System.out.println(data);
       System.out.println("*************************************");
  //      Thread.sleep(3000);
        // Print all the data using switch statement
        
        FileInputStream file1=new FileInputStream("C:\\Users\\Hp\\eclipse-workspace\\Selenium\\Employee\\Employee.xlsx"); 
        XSSFWorkbook work=new XSSFWorkbook(file1);

		XSSFSheet sheet=work.getSheet("Sheet1");
		
        int Row =sheet.getLastRowNum();
		System.out.println(Row);  
		int Col=sheet.getRow(0).getLastCellNum();
		System.out.println(Col);   
		
		for(int i=0;i<=Row;i++) {
			XSSFRow Row1=sheet.getRow(i);
			
			for(int j=0;j<Col;j++) {
				XSSFCell cell=Row1.getCell(j);
				
				switch(cell.getCellType()) {
				case STRING:
					System.out.print(cell.getStringCellValue());
					break;
					
				case NUMERIC:
					System.out.print(cell.getNumericCellValue());
					break;
					
				case BOOLEAN:
					System.out.print(cell.getBooleanCellValue());
					break;
				}
				System.out.print(" || ");
			}
			System.out.println();


	}
		  System.out.println("*************************************");
		  
		// 3 Print last row & last cell number
		
		  FileInputStream file2=new FileInputStream("C:\\Users\\Hp\\eclipse-workspace\\Selenium\\Employee\\Employee.xlsx");
		  String data1 = WorkbookFactory.create(file2).getSheet("Sheet1").getRow(4).getCell(4).getStringCellValue();
	        System.out.println(data1);
	}
}
