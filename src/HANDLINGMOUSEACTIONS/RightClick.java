package HANDLINGMOUSEACTIONS;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class RightClick {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        driver.get("https://demo.guru99.com/test/simple_context_menu.html");

        Actions a = new Actions(driver);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Right Click
        a.contextClick(driver.findElement(
            By.xpath("//span[text()='right click me']"))).perform();

        // Click on Delete
        driver.findElement(
            By.xpath("//span[text()='Delete']")).click();

        // Print Right Click Alert Message
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());

        System.out.println("Right Click Alert: " + alert.getText());

        alert.accept();

     // Double Click
        WebElement doubleClick = driver.findElement(
            By.xpath("//button[normalize-space()='Double-Click Me To See Alert']"));

        a.doubleClick(doubleClick).perform();

        // Print Double Click Alert Message
        Alert alert1 = wait.until(ExpectedConditions.alertIsPresent());

        System.out.println("Double Click Alert: " + alert1.getText());

        alert1.accept();

        // Close Browser
        driver.quit();
	}

}
