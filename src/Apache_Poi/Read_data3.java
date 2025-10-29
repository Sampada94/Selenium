package Apache_Poi;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Read_data3 {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		
		// to fetch string data from excel
		
		//WorkbookFactory is a class 
		
		// to fetch the data from excel sheet .we need to configure all apache poi jar file in our project
		// create an object of FileInputStream class with excel sheet path as an input(string)
		// to open an excel sheet weused create static method present in workbookFactory class
		// to open specific sheet in an excel we need to used getsheet("Sheetname") static method 
		// to identify specific row in sheet , used getRow() method
		// to identify specific cell in sheet , used getCell() method
		// to fetch string type information , used getStringCellValue() method
		// to fetch numerical type information , used getNumericCellValue() method
		// returen type of string method is string
		// return type of numeric method is double
		
		
		FileInputStream file=new FileInputStream("C:\\Users\\Hp\\Desktop\\Book1.xlsx");
  		String data=WorkbookFactory.create(file).getSheet("Sheet2").getRow(1).getCell(0).getStringCellValue();
		System.out.println(data);//Sampada
		
		FileInputStream file1=new FileInputStream("C:\\Users\\Hp\\Desktop\\Book1.xlsx");
		String data1=WorkbookFactory.create(file1).getSheet("Sheet2").getRow(2).getCell(0).getStringCellValue();
		System.out.println(data1);  // Divya
		
		
		FileInputStream file2=new FileInputStream("C:\\Users\\Hp\\Desktop\\Book1.xlsx");
		String data2=WorkbookFactory.create(file2).getSheet("Sheet2").getRow(3).getCell(0).getStringCellValue();
		System.out.println(data2);  // Prachi
		
		FileInputStream file3=new FileInputStream("C:\\Users\\Hp\\Desktop\\Book1.xlsx");
		double data3=WorkbookFactory.create(file3).getSheet("Sheet2").getRow(1).getCell(2).getNumericCellValue();
		System.out.println(data3);  //20.0
		
		FileInputStream file4=new FileInputStream("C:\\Users\\Hp\\eclipse-workspace\\Selenium\\TestData\\Book1.xlsx");
		double data4=WorkbookFactory.create(file4).getSheet("Sheet2").getRow(2).getCell(2).getNumericCellValue();
		System.out.println(data4);  //21.0
		
		//XXSFWorkbook - class 
		FileInputStream file5=new FileInputStream("C:\\Users\\Hp\\eclipse-workspace\\Selenium\\TestData\\Book1.xlsx");
		XSSFWorkbook workbook=new XSSFWorkbook(file5);
		double data5=workbook.getSheetAt(1).getRow(3).getCell(2).getNumericCellValue();
		System.out.println(data5);  //19.0
		
		
	}
}
