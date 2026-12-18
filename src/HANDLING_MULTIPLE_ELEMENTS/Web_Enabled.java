package HANDLING_MULTIPLE_ELEMENTS;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Web_Enabled {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.navigate().to("https://demoapps.qspiders.com/");
		driver.findElement(By.xpath("//li[text(='Disabled']")).click();Thread.sleep(2000);
		boolean res2=driver.findElement(By.id("name")).isEnabled();
		if(res2==true) { 
			System.out.println("Element is enabled");
			
			
		}else {
			System.out.println("Element is disabled");
		}
		
	}

}
