package HANDLINGFRAMES;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class NestedWithMultipleFrame {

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
                By.xpath("//*[normalize-space()='Nested with Multiple iframe']"))).click();

            // Switch to default content
            driver.switchTo().defaultContent();

            // Handle nested and multiple iframes
            handleFrames(driver);

            // Switch back to main page
            driver.switchTo().defaultContent();

        }

        public static void handleFrames(WebDriver driver) {

            // Enter username
            List<WebElement> username =
                driver.findElements(By.id("username"));

            if (!username.isEmpty() && username.get(0).isDisplayed()) {
                username.get(0).sendKeys("Krupa");
            }

            // Enter password
            List<WebElement> password =
                driver.findElements(By.id("password"));

            if (!password.isEmpty() && password.get(0).isDisplayed()) {
                password.get(0).sendKeys("12345");
            }

            // Find all iframes
            List<WebElement> frames =
                driver.findElements(By.tagName("iframe"));

            // Switch into each iframe
            for (int i = 0; i < frames.size(); i++) {

                try {

                    driver.switchTo().frame(i);

                    // Recursively handle child iframes
                    handleFrames(driver);

                    // Return to parent frame
                    driver.switchTo().parentFrame();

                } catch (Exception e) {

                    driver.switchTo().defaultContent();

                }
            }

	}

}
