package HANDLING_MULTIPLE_ELEMENTS;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class multiple_elements {

	public static void main(String[] args) throws InterruptedException{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/");
		Thread.sleep(2000);
		List<WebElement>checkbox=driver.findElements(By.xpath("//input[@type='checkbox']"));
		for(WebElement checkboxes:checkbox) {
			if(!checkboxes.isSelected()) {
				checkboxes .click();
				
				
			}
		}
		System.out.println("Total checkboxes:"+checkbox.size());
		driver.quit();
		

	}

}


