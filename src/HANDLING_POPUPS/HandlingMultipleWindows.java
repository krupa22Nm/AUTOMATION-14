package HANDLING_POPUPS;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingMultipleWindows {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://demoapps.qspiders.com/ui/browser?sublist=0");

        driver.findElement(By.xpath(
            "//*[text()='Multiple Windows']"
        )).click();

        driver.findElement(By.xpath(
            "//*[text()='Shop Now']"
        )).click();

        Set<String> allWindowAddress = driver.getWindowHandles();

        for (String windowAddress : allWindowAddress) {

            driver.switchTo().window(windowAddress);

            String title = driver.getTitle();

            if (title.contains("Mobile")) {

                driver.close(); // It will close the particular window

                break; // Transfer control exactly to that window
            }
        }

        driver.findElement(By.xpath(
            "//*[text()='Add to Cart']"
        )).click();

		

	}

}
