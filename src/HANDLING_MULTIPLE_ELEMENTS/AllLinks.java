package HANDLING_MULTIPLE_ELEMENTS;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AllLinks {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		WebElement ele= driver.findElement(By.tagName("a"));
		String Text=ele.getText();
		List<WebElement> allEleAddress = driver.findElements(By.tagName("a"));
		int count= allEleAddress.size();
		System.out.println("Number of links:"+count);
		for(int i=0;i<count;i++) {
			WebElement eleAddress= allEleAddress.get(i);
			String text=eleAddress.getText();
			System.out.println(text);
			
		}
		driver.quit();
		
		
		
	}
	

}
