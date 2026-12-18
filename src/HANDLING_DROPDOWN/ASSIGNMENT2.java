package HANDLING_DROPDOWN;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class ASSIGNMENT2 {

	public static void main(String[] args)throws InterruptedException{
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get(" file:///C:/Users/domin/OneDrive/Desktop/Day.html");
		WebElement day = driver.findElement(By.id("day"));
		Select s=new  Select(day);
		Thread.sleep(1000);
		List<WebElement> allOptions = s.getOptions();

        System.out.println("Day Dropdown");

        for (WebElement options : allOptions) {
            String text = options.getText();
            System.out.println(text);
        }

        WebElement month = driver.findElement(By.id("month"));
        Select s1 = new Select(month);
        Thread.sleep(1000);

        List<WebElement> allOpt = s1.getOptions();

        System.out.println("Month Dropdown");

        for (WebElement options : allOpt) {
            String text = options.getText();
            System.out.println(text);
        }

        WebElement year = driver.findElement(By.id("year"));
        Select s2 = new Select(year);
        Thread.sleep(1000);

        List<WebElement> all = s2.getOptions();

        System.out.println("Year Dropdown");

        for (WebElement options : all) {
            String text = options.getText();
            System.out.println(text);
        }

        driver.quit();
		

	}

}
