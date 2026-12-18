package HANDLING_MULTIPLE_ELEMENTS;

import java.util.List;
import java.util.concurrent.ConcurrentHashMap.KeySetView;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class flipkart {
	public static void main(String[] args)throws InterruptedException{
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");
		Thread.sleep(2000);
		WebElement search=driver.findElement(By.name("q"));
		search.sendKeys("iphone 14 pro max");
		search.sendKeys(Keys.ENTER);
		Thread.sleep(5000);
		List<WebElement>mobiles=driver.findElements(By.xpath("//div[contains(text(),'Apple iPhone 14 Pro Max')]"));
		List<WebElement>prices = driver.findElements(
	            By.xpath("//div[contains(text(),'Apple iPhone 14 Pro Max')]/following::div[contains(text(),'₹')]")
		        );
		 for (int i = 0; i < mobiles.size(); i++) {
	            System.out.println("Mobile Name: " + mobiles.get(i).getText());

	            if (i < prices.size()) {
	                System.out.println("Mobile Price: " + prices.get(i).getText());
	            }
	        }

	        driver.quit();

        
		        
		
		
		
	}

}
