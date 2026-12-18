package HANDLING_DROPDOWN;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class date {

	public static void main(String[] args)throws InterruptedException{
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://demoapps.qspiders.com/");
	     driver.findElement(By.xpath("//p[text()='UI Testing Concepts']")).click();
	     driver.findElement(By.xpath("//section[text()='Dropdown']")).click();
	     driver.findElement(By.id("female")).click();
         WebElement country=driver.findElement(By.id("//select[@id='country_code']"));
	     Select s1=newSelect(countrycode);
	     s1.selectByValue("91");

	        Thread.sleep(2000);

	        WebElement country = driver.findElement(
	                By.xpath("//select[@id='select3']"));

	        Select s2 = new Select(country);
	        s2.selectByIndex(7);

	        Thread.sleep(2000);

	        WebElement selectstate = driver.findElement(
	                By.xpath("//select[@id='select5']"));

	        Select s3 = new Select(selectstate);
	        s3.selectByVisibleText("Andhra Pradesh");

	        Thread.sleep(2000);

	        WebElement selectcity = driver.findElement(
	                By.xpath("//label[text()='City']/..//select"));

	        Select s4 = new Select(selectcity);
	        s4.selectByContainsVisibleText("Chitt");

	        Thread.sleep(2000);

	        WebElement quantity = driver.findElement(By.id("select7"));

	        Select s5 = new Select(quantity);
	        s5.selectByIndex(2);

	        Thread.sleep(2000);

	        driver.quit();

	     
	    
	     
	     
	     
	     
	     
	     
		
		
		
		
		
		

	}

}
