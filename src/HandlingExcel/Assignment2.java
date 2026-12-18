package HandlingExcel;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment2 {

	public static void main(String[] args)throws EncryptedDocumentException, IOException {

	        FileInputStream fis = new FileInputStream("./data/testscript.xlsx");
	        Workbook wb = WorkbookFactory.create(fis);

	        WebDriver driver = new ChromeDriver();

	        driver.manage().window().maximize();

	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

	        driver.get("https://www.cricbuzz.com/live-cricket-scorecard/2215/ind-vs-sl-final-inc-world-cup-2011");

	        driver.findElement(By.xpath("//div[text()='IND (2nd Inn)']")).click();

	        List<WebElement> batter = driver.findElements(
	                By.xpath("(//*[text()='Batter'])[2]/../../../../div/div/div[1]/div/div[1]"));

	        List<WebElement> run = driver.findElements(
	                By.xpath("(//*[text()='Batter'])[2]/../../../../div/div/div[1]/div/div[1]/div[1]"));

	        List<WebElement> ball = driver.findElements(
	                By.xpath("(//*[text()='Batter'])[2]/../../../../div/div/div[1]/div/div[1]/div[1]/following-sibling::div[1]"));

	        List<WebElement> four = driver.findElements(
	                By.xpath("(//*[text()='Batter'])[2]/../../../../div/div/div[1]/div/div[1]/div[1]/following-sibling::div[2]"));

	        List<WebElement> six = driver.findElements(
	                By.xpath("(//*[text()='Batter'])[2]/../../../../div/div/div[1]/div/div[1]/div[1]/following-sibling::div[3]"));

	        List<WebElement> sr = driver.findElements(
	                By.xpath("(//*[text()='Batter'])[2]/../../../../div/div/div[1]/div/div[1]/div[1]/following-sibling::div[4]"));

	        for (int i = 1; i < batter.size(); i++) {

	            Row row = wb.getSheet("cricbuzz").createRow(i);

	            row.createCell(0).setCellValue(batter.get(i).getText());
	            row.createCell(1).setCellValue(run.get(i).getText());
	            row.createCell(2).setCellValue(ball.get(i).getText());
	            row.createCell(3).setCellValue(four.get(i).getText());
	            row.createCell(4).setCellValue(six.get(i).getText());
	            row.createCell(5).setCellValue(sr.get(i).getText());

	        }

	        FileOutputStream fos = new FileOutputStream("./data/testscript.xlsx");

	        wb.write(fos);

	        driver.quit();


	}

}


