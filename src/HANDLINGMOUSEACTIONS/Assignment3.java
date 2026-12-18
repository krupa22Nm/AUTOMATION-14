package HANDLINGMOUSEACTIONS;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Assignment3 {

	public static void main(String[] args)throws InterruptedException{
			WebDriver driver=new ChromeDriver();
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
			driver.get("https://demoapps.qspiders.com/");
			driver.findElement(By.xpath("//p[text()='UI Testing Concepts']")).click();

	        driver.findElement(By.xpath("//section[text()='Mouse Actions']")).click();

	        driver.findElement(By.xpath("//section[text()='Drag & Drop']")).click();

	        driver.findElement(By.xpath("//a[text()='Drag Position']")).click();

	        WebElement drag1 = driver.findElement(
	            By.xpath("//div[text()='Mobile Charger']"));

	        WebElement drag2 = driver.findElement(
	            By.xpath("//div[text()='Laptop Charger']"));

	        WebElement drag3 = driver.findElement(
	            By.xpath("//div[text()='Mobile Cover']"));

	        WebElement drag4 = driver.findElement(
	            By.xpath("//div[text()='Laptop Cover']"));

	        WebElement drop = driver.findElement(
	            By.xpath("(//div[contains(@class,'drop-column')])[1]"));

	        WebElement drop1 = driver.findElement(
	            By.xpath("(//div[contains(@class,'drop-column')])[2]"));

	        Actions a = new Actions(driver);

	        Thread.sleep(2000);

	        a.dragAndDrop(drag1, drop).perform();

	        a.dragAndDrop(drag2, drop1).perform();

	        a.dragAndDrop(drag3, drop).perform();

	        a.dragAndDrop(drag4, drop1).perform();

	        driver.quit();
			

	}

}
