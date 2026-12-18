package HandlingExcel;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration; 
import java.util.Properties;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Shoppersstack {


	public static void main(String[] args) throws IOException, InterruptedException {

        FileInputStream fis = new FileInputStream("./data/testscript.xlsx");
        Workbook wb = WorkbookFactory.create(fis);

        int rowindex = wb.getSheet("ShopperStack").getLastRowNum();

        for (int i = 1; i <= rowindex; i++) {

            WebDriver driver = new ChromeDriver();

            driver.manage().window().maximize();

            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

            driver.get("https://www.shoppersstack.com/");

            Thread.sleep(1000);

            driver.findElement(By.id("loginBtn")).click();

            Thread.sleep(1000);

            driver.findElement(By.id("Create Account")).click();

            Thread.sleep(1000);

            Row row = wb.getSheet("ShopperStack").getRow(i);

            String fn = row.getCell(0).getStringCellValue();
            String ln = row.getCell(1).getStringCellValue();
            String ph = row.getCell(2).getStringCellValue();
            String email = row.getCell(3).getStringCellValue();
            String pwd = row.getCell(4).getStringCellValue();
            String conpwd = row.getCell(5).getStringCellValue();

            driver.findElement(By.id("First Name")).sendKeys(fn);
            Thread.sleep(1000);

            driver.findElement(By.id("Last Name")).sendKeys(ln);
            Thread.sleep(1000);

            driver.findElement(By.id("Phone Number")).sendKeys(ph);
            Thread.sleep(1000);

            driver.findElement(By.id("Email Address")).sendKeys(email);
            Thread.sleep(1000);

            driver.findElement(By.id("Password")).sendKeys(pwd);
            Thread.sleep(1000);

            driver.findElement(By.id("Confirm Password")).sendKeys(conpwd);
            Thread.sleep(1000);

            driver.findElement(By.xpath("//span[text()='gender']")).click();

            driver.findElement(By.xpath("//span[text()='Male']")).click();

            driver.findElement(By.id("submit")).click();

            Thread.sleep(1000);

            driver.quit();
        }

        wb.close();
        fis.close();


	}

}
