package Apache_Poi;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Read_data4 {

	public static void main(String[] args) throws IOException {
		
		String file=".//TestData//StudentInfo.xlsx";
		FileInputStream file1=new FileInputStream(file);
		
		XSSFWorkbook work=new XSSFWorkbook(file1);

		XSSFSheet sheet=work.getSheetAt(3);
		
		int Row =sheet.getLastRowNum();
		System.out.println(Row);  // 18
		int Col=sheet.getRow(1).getLastCellNum();
		System.out.println(Col);   //3
		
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
				System.out.print("  ");
			}
			System.out.println();
		}
		
	}

}
