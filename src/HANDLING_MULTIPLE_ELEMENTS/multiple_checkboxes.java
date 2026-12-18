package HANDLING_MULTIPLE_ELEMENTS;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class multiple_checkboxes {
public static void main(String[] args)throws InterruptedException{
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://demoapps.qspiders.com/");
	Thread.sleep(2000);
	driver.findElement(By.xpath("//*contains(.,'UI Testing Concepts')]")).click();
	Thread.sleep(2000);
	driver.findElement(By.xpath("//*[normailize-space()='Checkbox']")).click();
	Thread.sleep(2000);
	driver.findElement(By.xpath("//*[normalize-space()='Selected']")).click();
	Thread.sleep(2000);
    List<WebElement>checkboxes=driver.findElements(By.xpath("//input[@type='checkbox']"));
	for (WebElement checkbox : checkboxes) {
        if (!checkbox.isSelected()) {
            checkbox.click();
        }
    }

    System.out.println("Total checkboxes: " + checkboxes.size());

    driver.quit();
    
	
	
	
	
	
	
}
}
