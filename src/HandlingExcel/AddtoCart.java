package HandlingExcel;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.time.Duration;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AddtoCart {

	public static void main(String[] args) throws IOException,InterruptedException{
        FileInputStream fis = new FileInputStream("./data/testscript.xlsx");
        Workbook wb=WorkbookFactory.create(fis);
        int rowIndex = wb.getSheet("Sheet2").getLastRowNum();

        for(int i = 1; i <= rowIndex; i++)
        {
            Row row = wb.getSheet("Sheet2").getRow(i);

            String un = row.getCell(0).getStringCellValue();
            String pwd = row.getCell(1).getStringCellValue();
            String pn = row.getCell(2).getStringCellValue();
            String fn = row.getCell(3).getStringCellValue();
            String ln = row.getCell(4).getStringCellValue();
            String pc = row.getCell(5).getStringCellValue();
            String expectedPrice = row.getCell(6).getStringCellValue();

            ChromeOptions options = new ChromeOptions();
            options.addArguments("--incognito");

            WebDriver driver = new ChromeDriver(options);

            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

            driver.get("https://www.saucedemo.com/");

            driver.findElement(By.id("user-name")).sendKeys(un);
            driver.findElement(By.id("password")).sendKeys(pwd);
            driver.findElement(By.id("login-button")).click();

            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.className("inventory_list")));

            driver.findElement(By.xpath("//div[text()='" + pn + "']")).click();

            Thread.sleep(2000);

            driver.findElement(By.id("add-to-cart")).click();

            driver.findElement(By.className("shopping_cart_link")).click();

            driver.findElement(By.id("checkout")).click();

            driver.findElement(By.id("first-name")).sendKeys(fn);
            driver.findElement(By.id("last-name")).sendKeys(ln);
            driver.findElement(By.id("postal-code")).sendKeys(pc);

            driver.findElement(By.id("continue")).click();

            String actualPrice = driver.findElement(
                    By.className("inventory_item_price")).getText();

            if(actualPrice.equals(expectedPrice))
            {
                driver.findElement(By.id("finish")).click();

                String text = driver.findElement(
                        By.className("complete-header")).getText();

                System.out.println(text);

                row.createCell(7).setCellValue(text);
            }
            else
            {
                row.createCell(7).setCellValue(
                        "Price is not same as expected");
            }

            driver.quit();
        }

       

        FileOutputStream fos = new FileOutputStream("data.xlsx");
        wb.write(fos);
        fos.close();
        wb.close();

		

	}

}
