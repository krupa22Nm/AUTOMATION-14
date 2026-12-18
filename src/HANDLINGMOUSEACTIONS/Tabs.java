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

public class Tabs {

	public static void main(String[] args)throws InterruptedException{
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		driver.get("https://demoapps.qspiders.com/");
		 Actions a = new Actions(driver);

	        try {

	            // Open website
	            driver.get("https://demoapps.qspiders.com/ui/mouseHover/tab?sublist=3");

	            // Wait for page to load
	            wait.until(d -> 
	                ((org.openqa.selenium.JavascriptExecutor)d)
	                .executeScript("return document.readyState")
	                .equals("complete"));

	            // Mouse hover on Men
	            WebElement men = wait.until(d -> {
	                List<WebElement> elements = d.findElements(
	                    By.xpath("//*[normalize-space()='Men']")
	                );

	                for (WebElement e : elements) {
	                    if (e.isDisplayed()) {
	                        return e;
	                    }
	                }
	                return null;
	            });

	            a.moveToElement(men).perform();

	            // Mouse hover on Top Wear
	            WebElement topWear = wait.until(d -> {
	                List<WebElement> elements = d.findElements(
	                    By.xpath("//*[normalize-space()='Top Wear']")
	                );

	                for (WebElement e : elements) {
	                    if (e.isDisplayed()) {
	                        return e;
	                    }
	                }
	                return null;
	            });

	            a.moveToElement(topWear).perform();

	            // Click on T-shirts
	            WebElement tshirts = wait.until(d -> {
	                List<WebElement> elements = d.findElements(
	                    By.xpath("//*[normalize-space()='T-shirts']")
	                );

	                for (WebElement e : elements) {
	                    if (e.isDisplayed() && e.isEnabled()) {
	                        return e;
	                    }
	                }
	                return null;
	            });

	            tshirts.click();

	            // Click on 10% or more
	            WebElement discount = wait.until(d -> {
	                List<WebElement> elements = d.findElements(
	                    By.xpath("//*[contains(normalize-space(.),'10% or more')]")
	                );

	                for (WebElement e : elements) {
	                    if (e.isDisplayed() && e.isEnabled()) {
	                        return e;
	                    }
	                }
	                return null;
	            });

	            discount.click();

	            System.out.println("Assignment completed successfully");

	        } catch (Exception e) {

	            System.out.println("Error: " + e.getMessage());

	        } finally {

	            driver.quit();
	        }
    }

	}


