package METHODS_OF_WEBDRIVER;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ClassAssignment {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("http://49.249.29.4:8888/");
		WebElement username=driver.findElement(By.xpath("//input[@name='user_name']"));
		username.sendKeys("admin");
		WebElement password=driver.findElement(By.xpath("//input[@name='user_password']"));
		password.sendKeys("admin");
		WebElement login=driver.findElement(By.xpath("//input[@id='submitButton']"));
		login.click();
		WebElement contactlink = driver.findElement(By.xpath("//a[text()='Contacts']"));
		contactlink.click();
		WebElement onclick=driver.findElement(By.xpath("//img[contains(text().'onclick']"));
		onclick.click();
		
		
				
		
	}

}
