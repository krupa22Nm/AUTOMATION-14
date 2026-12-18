package HANDLING_POPUPS;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ChildWindow {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://secure.indeed.com/");

        driver.findElement(By.id("apple-signin-button")).click();

        String parentWID = driver.getWindowHandle();

        System.out.println("Parent address: " + parentWID);

        Set<String> allWindowID = driver.getWindowHandles();

        for (String windowID : allWindowID) {
            driver.switchTo().window(windowID);
        }

        System.out.println(driver.getTitle());

        driver.quit();

	}

}
