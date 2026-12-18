package HANDLINGMOUSEACTIONS;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;


public class HandlingDragandDrop {
	

	public static void main(String[] args)throws InterruptedException{
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
driver.get("https://demoapps.qspiders.com/");
		
//Navigate to Drag and Drop
driver.findElement(By.xpath("//*[contains(text(),'UI Testing Concepts')]")).click();

driver.findElement(By.xpath("//*[contains(text(),'Mouse Actions')]")).click();

driver.findElement(By.xpath("//*[contains(text(),'Drag and Drop')]")).click();

Actions a = new Actions(driver);

// Locate all 4 draggable elements
WebElement source1 = driver.findElement(By.id("drag1"));
WebElement source2 = driver.findElement(By.id("drag2"));
WebElement source3 = driver.findElement(By.id("drag3"));
WebElement source4 = driver.findElement(By.id("drag4"));

// Locate drop area
WebElement droparea = driver.findElement(By.id("droparea"));

// Drag and drop all 4 elements
a.dragAndDrop(source1, droparea).perform();

a.dragAndDrop(source2, droparea).perform();

a.dragAndDrop(source3, droparea).perform();

a.dragAndDrop(source4, droparea).perform();

Thread.sleep(2000);

driver.quit();
		
		
		
		
		
}
}
