package HANDLING_DROPDOWN;


import java.lang.foreign.Linker.Option;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class team {

	public static void main(String[] args)throws InterruptedException{
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("file:///C:/Users/domin/OneDrive/Desktop/desktop.html");
		WebElement dropdownAddress=driver.findElement(By.id("player"));
		Select s=new Select(dropdownAddress);Thread.sleep(1000);
		s.selectByIndex(0);Thread.sleep(1000);
		s.selectByValue("B");Thread.sleep(1000);
		s.selectByVisibleText("Rahul");Thread.sleep(1000);
		s.selectByContainsVisibleText("Dhoni");Thread.sleep(1000);
		s.deselectByVisibleText("Dhoni");Thread.sleep(1000);
		s.deselectByValue("C");Thread.sleep(1000);
		s.deselectByIndex(1);Thread.sleep(1000);
		s.deSelectByContainsVisibleText("Virat");Thread.sleep(1000);
		s.deselectAll();Thread.sleep(1000);
		
		WebElement firstEle=s.getFirstSelectedOption();
		System.out.println(firstEle.getText());
		List<WebElement>allSelOptions=s.getAllSelectedOptions();
		for(int i=0;i<allSelOptions.size();i++) {
			WebElement selOptions=allSelOptions.get(i);
			String text=selOptions.getText();
			System.out.println(text);
		
			
		}
		List<WebElement> allOptions=s.getOptions();
		for(WebElement options:allOptions){
		String text=options.getText();
		System.out.println(text);
		}
		
		boolean result=s.isMultiple();
		if(result==true) {
			System.out.println("Dropdown is multi select");
	
				
			}
		else {
			System.out.println("Dropdown is single select");
		}
		driver.quit();
		
		
		
		
		

	

	}

}
