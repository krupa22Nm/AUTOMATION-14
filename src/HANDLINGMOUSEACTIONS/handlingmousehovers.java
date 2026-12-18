package HANDLINGMOUSEACTIONS;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class handlingmousehovers {

	public static void main(String[] args)throws InterruptedException{
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

		driver.get("https://demoapps.qspiders.com/");
		// Navigate to Mouse Hover
        wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//*[contains(text(),'UI Testing Concepts')]"))).click();

        wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//*[normalize-space()='Mouse Actions']"))).click();

        wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//*[normalize-space()='Mouse Hover']"))).click();

        // Create Actions class
        Actions a = new Actions(driver);

        // Locate rating star
        WebElement rating = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.xpath("(//*[name()='svg'])[last()]")
            )
        );

        // Mouse hover and click on star
        a.moveToElement(rating)
         .pause(Duration.ofSeconds(1))
         .click()
         .perform();

        // Print selected rating
        System.out.println("Rating selected successfully");

     // Enter description
        List<WebElement> fields = driver.findElements(
            By.cssSelector("textarea, input")
        );

        WebElement description = null;

        for (WebElement field : fields) {
            if (field.isDisplayed() && field.isEnabled()) {
                description = field;
                break;
            }
        }

        if (description != null) {
            description.sendKeys("Good experience");
        } else {
            System.out.println("Description field not found");
        }
    
        Thread.sleep(2000);

        driver.quit();

	}

}
