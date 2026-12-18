package LEARN_WEB_ELEMENT_METHODS;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ALLLINKS {

	public static void main(String[] args)throws InterruptedException{
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//p[contains(text(),'UI Testing')]")).click();
		Thread.sleep(2000);
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[text()='Selected']")).click();
		Thread.sleep(2000);
		List<WebElement>checkbox = driver.findElements(By.xpath("//input[@type='checkbox']"));
		Thread.sleep(2000);
		for(WebElement box:checkbox) {
			if(!box.isSelected()) {
			box.click();

			}
		}
	}
}




