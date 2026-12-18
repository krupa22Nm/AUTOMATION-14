package HANDLING_MULTIPLE_ELEMENTS;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ALLsuggestions {

	public static void main(String[] args) throws InterruptedException{
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get(" https://www.amazon.in/");
		Thread.sleep(2000);
		driver.findElement(By.id("//input[@id='twotabsearchtextbox")).sendKeys("iphone");
	    Thread.sleep(2000);
		List<WebElement> allsuggs = driver.findElements(By.xpath("//div[contains(text(),'iphone')]"));
		int count=allsuggs.size();
		System.out.println("count of all sugg:"+count);
		Thread.sleep(2000);
		
		
		
		
		}
		
		
		
	    
	    
	    
	    
				
		
		

	}

