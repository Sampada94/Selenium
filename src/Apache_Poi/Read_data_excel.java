package Apache_Poi;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Read_data_excel {

	public static void main(String[] args) throws IOException {
		
		
        String path="C:\\Users\\Hp\\Desktop\\software testing\\Readdata_excel\\Data1.xlsx";
		
		FileInputStream file=new FileInputStream(path);   // to open the file
		
//		XSSFWorkbook workbook = new XSSFWorkbook(file);
		
//		String data = workbook.getSheetAt(0).getRow(1).getCell(1).getStringCellValue();
		
		String data1=WorkbookFactory.create(file).getSheet("Sheet1").getRow(0).getCell(0).getStringCellValue();
		
	//	System.out.println(data);
		
		System.out.println(data1);
		
	}
	
}
