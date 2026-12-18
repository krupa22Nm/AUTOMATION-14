package HANDLING_POPUPS;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BrowserWindow {

	public static void main(String[] args)throws InterruptedException{
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://demoapps.qspiders.com/");
		 driver.findElement(By.xpath("//*[text()='UI Testing Concepts']")).click();

	        driver.findElement(By.xpath("//*[text()='Popups']")).click();

	        driver.findElement(By.xpath("//*[text()='Browser Windows']")).click();

	        driver.findElement(By.xpath("(//*[text()='view more'])[1]")).click();

	        driver.findElement(By.xpath("(//*[text()='view more'])[2]")).click();

	        Set<String> allwindows = driver.getWindowHandles();

	        for (String window : allwindows) {

	            driver.switchTo().window(window);

	            System.out.println(driver.getTitle());

	            driver.close();
	        }

	        driver.quit();
	}
}


