package DataDrivenTesting;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadAllDataFromSheet {
	
	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		FileInputStream fis = new FileInputStream("./src/test/resources/test1.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sheet = wb.getSheet("Sheet1");
		
		// Get Last Row Number for For-Loop iteration, that will iterate all rows
		int lastRow = sheet.getLastRowNum();
		
		for(int i=1;i<=lastRow;i++){
			
			// Get Last cell Number for For-Loop iteration, that will iterate all cells of row from 1st for loop
			short cellsCount = sheet.getRow(i).getLastCellNum();
			
			Row row = sheet.getRow(i);
			
			for(int j=0;j<cellsCount;j++) {
				 Cell cell = row.getCell(j);
				 
				 //Check Cell type
				 CellType cellType = cell.getCellType();
				 
				 //Variable to Store Cell Value after check its type
				 String cellValue = null;
				 
				 //If block will check String Type value, if true will assign String value in cellValue
				 if(cellType == cellType.STRING) {
					 cellValue=cell.getStringCellValue();
				 }
				 
				 //elseIf block will check numeric Type value, if true will assign String value in cellValue
				 else if (cellType == cellType.NUMERIC) {
					 Long cellNumericValue = (long) cell.getNumericCellValue();
					 cellValue= cellNumericValue.toString();
				}
				 // Tab Space
				 System.out.print(cellValue + "\t");
			}
			// Next Line
			System.out.print("\n");
			
		}
		
	}

}
