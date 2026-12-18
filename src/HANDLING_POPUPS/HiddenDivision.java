package HANDLING_POPUPS;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class HiddenDivision {

	public static void main(String[] args)throws InterruptedException{
			WebDriver driver=new ChromeDriver();
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
			driver.get("https://demoapps.qspiders.com/");Thread.sleep(1000);

			driver.findElement(By.xpath("//*[text()='UI Testing Concepts']")).click();
			Thread.sleep(1000);

			driver.findElement(By.xpath("//*[text()='Popups']")).click();
			Thread.sleep(1000);

			driver.findElement(By.xpath("//*[text()='Hidden division']")).click();
			Thread.sleep(1000);

			driver.findElement(By.xpath("//*[text()='Add Customer']")).click();
			Thread.sleep(1000);

			driver.findElement(By.id("customerName")).sendKeys("Krupa");
			Thread.sleep(1000);

			driver.findElement(By.id("customerEmail")).sendKeys("krupalanka91@gmail.com");
			Thread.sleep(1000);

			WebElement product = driver.findElement(By.id("prod"));
			Thread.sleep(1000);

			Select s = new Select(product);
			Thread.sleep(1000);

			s.selectByContainsVisibleText("Mobile");
			Thread.sleep(1000);

			driver.findElement(By.id("message")).sendKeys("Don't have mobile");
			Thread.sleep(1000);

			driver.findElement(By.xpath("//*[text()='Submit']")).click();
			Thread.sleep(1000);
			
			driver.quit();
			
	}

}
