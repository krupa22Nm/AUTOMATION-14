package LEARN_WEB_ELEMENT_METHODS;


import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Webtable {

	public static void main(String[] args)throws InterruptedException{
		
	
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//p[text()='UI Testing Concepts']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//section[text()='Web Table']")).click();		
		Thread.sleep(2000);
		List<WebElement>rows = driver.findElements(By.xpath("//table//tr"));
		int count=rows.size();
		System.out.println("Total rows: "+count);
		for(WebElement row:rows){
			String text = row.getText();
			System.out.println( text );
		}
		driver.quit();
		

	}

}
