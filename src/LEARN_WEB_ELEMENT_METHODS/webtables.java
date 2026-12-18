package LEARN_WEB_ELEMENT_METHODS;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class webtables {
	public static void main(String[] args) throws InterruptedException{
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//*[contains(.,'UI Testing Concepts')]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//*[contains(.,'WebTable')]")).click();
		Thread.sleep(2000);
		List<WebElement> rows=driver.findElements(By.xpath("//table//tr'"));
		System.out.println("Total rows: " + rows.size());

        for (WebElement row : rows) {
            System.out.println(row.getText());
        }

        driver.quit();
		
		
		
		
	}

}
