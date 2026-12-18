package HandlingExcel;

import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ReadMultipleData {
public static void main(String[] args) throws Exception {

			        FileInputStream fis = new FileInputStream("./data/Book1.xlsx");

			        Workbook wb = WorkbookFactory.create(fis);

			        int rowIndex = wb.getSheet("MultipleData").getLastRowNum();

		
			        for (int i = 1; i <= rowIndex; i++) {

			            int cellCount = wb.getSheet("MultipleData").getRow(i).getLastCellNum();

			            String firstName = wb.getSheet("MultipleData").getRow(i).getCell(0).getStringCellValue();

			            String lastName = wb.getSheet("MultipleData").getRow(i).getCell(1).getStringCellValue();

			            String mobile = new DataFormatter().formatCellValue(wb.getSheet("MultipleData").getRow(i).getCell(2));

			            String email = wb.getSheet("MultipleData").getRow(i).getCell(3).getStringCellValue();

			            String password = wb.getSheet("MultipleData").getRow(i).getCell(4).getStringCellValue();

			            WebDriver driver = new ChromeDriver();

			            driver.manage().window().maximize();

			            driver.get("https://shoppersstack.com/");

			            Thread.sleep(3000);

			            driver.findElement(By.xpath("//*[contains(text(),'Login')]")).click();

			            Thread.sleep(3000);

			            driver.findElement(By.xpath("//*[contains(text(),'Create Account')]")).click();

			            Thread.sleep(3000);

			            driver.findElement(By.xpath("//input[@placeholder='First Name']")).sendKeys(firstName);

			            driver.findElement(By.xpath("//input[@placeholder='Last Name']")).sendKeys(lastName);

			            driver.findElement(By.xpath("//input[@type='tel']")).sendKeys(mobile);

			            driver.findElement(By.xpath("//input[@type='email']")).sendKeys(email);

			            driver.findElement(By.xpath("//input[@type='password']")).sendKeys(password);

			            driver.quit();
			        }

			        wb.close();
			        fis.close();
        
        
		 }
}

