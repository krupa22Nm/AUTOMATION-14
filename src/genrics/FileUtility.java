package genrics;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class FileUtility {

		/**
	     * It is a generic method to read the data from property file
	     * @param keyName
	     * @return value based on mentioned key name
	     * @throws IOException
	     */
		public String getPropertyData(String keyName) throws IOException {

	        FileInputStream fis = new FileInputStream("./data/commondata.properties");

	        Properties p = new Properties();
	        p.load(fis);

	        String value = p.getProperty(keyName);
	        return value;
	    }

	    public String getExcelData(String sheetName, int rowIndex, int cellIndex)
	            throws EncryptedDocumentException, IOException {

	        FileInputStream fis = new FileInputStream("./data/testscript.xlsx");

	        Workbook wb = WorkbookFactory.create(fis);

	        String value = wb.getSheet(sheetName).getRow(rowIndex).getCell(cellIndex).getStringCellValue();

	        return value;
	    }

	    public void setExcelData(String sheetName, int rowIndex, int cellIndex, String value)
	            throws EncryptedDocumentException, IOException {

	        FileInputStream fis = new FileInputStream("./data/testscript.xlsx");

	        Workbook wb = WorkbookFactory.create(fis);

	        wb.getSheet(sheetName).getRow(rowIndex).createCell(cellIndex).setCellValue(value);

	        FileOutputStream fos = new FileOutputStream("./data/testscript.xlsx");

	        wb.write(fos);

	}

}


