package HANDLING_DROPDOWN;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class dateofbirth {

	public static void main(String[] args)throws InterruptedException{
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("file:///C:/Users/domin/OneDrive/Desktop/desktop.html");
		WebElement day=driver.findElement(By.id("day"));
		 Select s1 = new Select(day);
		    Thread.sleep(2000);
		    s1.selectByVisibleText("15");

		    WebElement month = driver.findElement(By.id("month"));
		    Select s2 = new Select(month);
		    Thread.sleep(2000);
		    s2.selectByIndex(7);

		    WebElement year = driver.findElement(By.id("year"));
		    Select s3 = new Select(year);
		    Thread.sleep(2000);
		    s3.selectByValue("2005");

	}

}
