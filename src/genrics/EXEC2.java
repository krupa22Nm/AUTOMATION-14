package genrics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class EXEC2 {

	public static void main(String[] args) throws Exception{
	    
	        FileUtility f = new FileUtility();

	        String url = f.getPropertyData("url");

	         WebDriver driver = new ChromeDriver();
	         driver.get(url);

	        String email = f.getPropertyData("email");
	        String pwd = f.getPropertyData("pwd");

	        String data1 = f.getExcelData("Sheet1", 1, 1);
	        String data2 = f.getExcelData("Sheet3", 11, 7);

	        System.out.println(data1);
	        System.out.println(data2);

	        f.setExcelData("Sheet2", 1, 0, "Automation");
	        f.setExcelData("Sheet3", 11, 12, "Spiders");

	         driver.findElement(By.id("login")).click();
	         driver.findElement(By.id("email")).sendKeys(email);
	         driver.findElement(By.id("password")).sendKeys(pwd);

	}

}

