package HANDLINGFRAMES;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WindowAlertFrame {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        driver.get("https://demoapps.qspiders.com/");
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//p[text()='UI Testing Concepts']"))).click();

            wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//section[text()='Frames']"))).click();

            wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//section[text()='iframes']"))).click();

            wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//*[normalize-space()='Window Alert Frame']"))).click();

            // Switch to iframe
            wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(0));

            // Click the alert button
            wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button"))).click();

            // Switch to alert
            Alert alert = wait.until(
                ExpectedConditions.alertIsPresent());

            // Accept the alert
            alert.accept();

            // Switch back to main webpage
            driver.switchTo().defaultContent();


	}

}
