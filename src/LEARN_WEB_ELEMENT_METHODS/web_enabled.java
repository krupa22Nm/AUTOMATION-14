package LEARN_WEB_ELEMENT_METHODS;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class web_enabled {

	public static void main(String[] args)  throws InterruptedException{
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com");
		Thread.sleep(5000);
		boolean res= driver.findElement(By.xpath("//div[text()='My Profile']")).isDisplayed();
		if(res==true)
		{
			System.out.println("Element is Displayed");
			
		}
		else {
			System.out.println("Element is not Displayed");
		}
		
		
		
		
		

	}

}
