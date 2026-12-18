package HANDLING_DROPDOWN;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class ASSIGNMENT3 {
	public static void main(String[] args)throws InterruptedException{
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("file:///C:/Users/domin/OneDrive/Desktop/Day.html");
		WebElement month = driver.findElement(By.id("month"));
		Select s = new Select(month);
		List<WebElement> options = s.getOptions();

        List<String> allOpt = new ArrayList<String>();

        Thread.sleep(1000);

        for (WebElement option : options) {
            String text = option.getText();
            allOpt.add(text);
        }

       Collections.sort(allOpt);

        Thread.sleep(1000);

        System.out.println("Ascending Order");

        for (String monthDropdown : allOpt) {
            Thread.sleep(1000);
            System.out.println(monthDropdown);
        }

        driver.quit();
		
	}

}
