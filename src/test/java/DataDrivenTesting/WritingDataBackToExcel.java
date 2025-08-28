package DataDrivenTesting;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class WritingDataBackToExcel {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		// TODO Auto-generated method stub
FileInputStream fis= new FileInputStream("./src/test/resources/E22.xlsx");
Workbook wb = WorkbookFactory.create(fis);
 Sheet Sh = wb.getSheet("CreateProduct");
 Row row = Sh.getRow(1);
 Cell cell= row.createCell(5);
 cell.setCellType(CellType.STRING);
 cell.setCellValue("Typpass");
 FileOutputStream fos = new FileOutputStream("./src/test/resources/E22.xlsx");
 wb.write(fos);
 wb.close();
 
 

	}

}
