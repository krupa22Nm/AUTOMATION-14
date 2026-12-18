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

public class YonoBussinessLogic {

	public static void main(String[] args) {
		
	
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		  WebDriverWait wait =new WebDriverWait(driver, Duration.ofSeconds(15));

	       // Open URL
	        driver.get("https://yonobusiness.sbi.bank.in/yonobusinesslogin");

	        // Locate User ID
	        List<WebElement> inputs =
	            driver.findElements(By.tagName("input"));

	        WebElement userId = null;

	        for (WebElement element : inputs) {

	            String type = element.getAttribute("type");

	            if (element.isDisplayed()
	                && element.isEnabled()
	                && ("text".equalsIgnoreCase(type)
	                || "email".equalsIgnoreCase(type))) {

	                userId = element;
	                break;
	            }
	        }

	        if (userId == null) {
	            throw new RuntimeException("User ID field not found");
	        }

	        userId.sendKeys("TEST_USER_ID");

	        // Locate Password
	        WebElement password = wait.until(
	            ExpectedConditions.visibilityOfElementLocated(
	                By.xpath("//input[@type='password']")
	            )
	        );

	        password.sendKeys("TEST_PASSWORD");

	        // Locate Eye Icon
	        WebElement eyeIcon = wait.until(
	            ExpectedConditions.elementToBeClickable(
	                By.xpath("//input[@type='password']/following::button[1]")
	            )
	        );

	        // Perform Click and Hold
	        Actions a = new Actions(driver);

	        a.clickAndHold(eyeIcon)
	         .pause(Duration.ofSeconds(3))
	         .release()
	         .perform();

	        // Close Browser
	        driver.quit();

}
}