package HANDLING_POPUPS;


import java.time.Duration;
import java.util.List;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class javaScrpirPopups {

	public static void main(String[] args)throws InterruptedException{
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		 driver.get("https://demoapps.qspiders.com/");

	        Thread.sleep(2000);

	        driver.findElement(By.xpath("//*[text()='UI Testing Concepts']")).click();
	        Thread.sleep(1000);

	        driver.findElement(By.xpath("//*[text()='Popups']")).click();
	        Thread.sleep(1000);

	        driver.findElement(By.xpath("//*[text()='Javascript']")).click();
	        Thread.sleep(1000);

	        List<WebElement> checkboxes = driver.findElements(By.xpath("//input[@type='checkbox']"));

	        for (WebElement checkbox : checkboxes) {
	            if (!checkbox.isSelected()) {
	                checkbox.click();
	            }
	        }

	        Thread.sleep(1000);

	        driver.findElement(By.xpath("//button[contains(text(),'Delete')]")).click();
	        Thread.sleep(1000);

	        Alert a = driver.switchTo().alert();
	        a.accept();
	        String pageText = driver.findElement(By.tagName("body")).getText();

	        for (String line : pageText.split("\n")) {
	            if (line.toLowerCase().contains("empty") ||
	                line.toLowerCase().contains("no data")) {
	                System.out.println(line);
	            }
	        }
	        Thread.sleep(1000);
	        
	        driver.quit();

	}

}

