package HANDLINGMOUSEACTIONS;

import java.time.Duration;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class HandlingDoubleClick {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(6));
		driver.get("https://demoapps.qspiders.com/ui/button/buttonDouble?sublist=2");
		 WebElement ele = driver.findElement(By.xpath("//button[normalize-space()='Yes']"));
         Actions a = new Actions(driver);
         a.doubleClick(ele).perform();

		    }
		
		
    }


