package LEARN_WEB_ELEMENT_METHODS;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class checkboxselected {

	public static void main(String[] args) throws InterruptedException{
		
		WebDriver driver=new ChromeDriver();
		driver.navigate().to("https://demoapps.qspiders.com/ui/checkbox");
        WebElement checkbox= driver.findElement(By.xpath("//input[@type='checkbox']"));
        boolean res3 = checkbox.isSelected();

		if(res3==true) {
		    System.out.println("Checkbox is selected");
		}
		else {
		    System.out.println("Checkbox is not selected");
		}
	}
}

		