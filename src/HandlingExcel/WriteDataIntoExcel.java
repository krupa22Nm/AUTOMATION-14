package HandlingExcel;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class WriteDataIntoExcel {

	public static void main(String[] args)throws EncryptedDocumentException, IOException {
		 FileInputStream fis = new FileInputStream("./data/testscript.xlsx");

	        Workbook wb = WorkbookFactory.create(fis);

	        String value = wb.getSheet("sheet1")
	                .getRow(1).getCell(1).getStringCellValue();

	        System.out.println(value);

	        wb.getSheet("sheet1").getRow(1).getCell(1).setCellValue("Krupa");

	        FileOutputStream fos = new FileOutputStream("./data/testscript.xlsx");

	        wb.write(fos);

        


	        
	}

}

