package HANDLING_POPUPS;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ShopperStackCompare {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(15));
		 try {
	            driver.manage().window().maximize();

	            // Open ShoppersStack
	            driver.get("https://shoppersstack.com/");

	            // Click Login
	            wait.until(ExpectedConditions.elementToBeClickable(
	                By.xpath("//*[contains(text(),'Login')]")
	            )).click();

	            // Enter email
	            wait.until(ExpectedConditions.visibilityOfElementLocated(
	                By.xpath("//input[@type='email']")
	            )).sendKeys(System.getenv("SHOPPERS_EMAIL"));

	            // Enter password
	            driver.findElement(
	                By.xpath("//input[@type='password']")
	            ).sendKeys(System.getenv("SHOPPERS_PASSWORD"));

	            // Click Login button
	            driver.findElement(
	                By.xpath("//button[contains(text(),'Login')]")
	            ).click();

	            // Click first product
	            WebElement product = wait.until(
	                ExpectedConditions.elementToBeClickable(
	                    By.xpath("(//a[contains(@href,'product')])[1]")
	                )
	            );

	            product.click();

	            // Fetch product name
	            String productName = wait.until(
	                ExpectedConditions.visibilityOfElementLocated(
	                    By.tagName("h1")
	                )
	            ).getText();

	            System.out.println("Product Name: " + productName);

	            // Fetch product price
	            String price = driver.findElement(
	                By.xpath("//*[contains(text(),'₹')]")
	            ).getText();

	            System.out.println("Product Price: " + price);

	            // Click Compare symbol
	            driver.findElement(
	                By.xpath("//*[contains(@title,'Compare') or contains(@aria-label,'Compare')]")
	            ).click();

	            // Store current window
	            String parent = driver.getWindowHandle();

	            // Navigate to Amazon
	            driver.switchTo().newWindow(
	                org.openqa.selenium.WindowType.TAB
	            );

	            driver.get("https://www.amazon.in/");

	            // Enter product name in Amazon search
	            WebElement searchBox = wait.until(
	                ExpectedConditions.visibilityOfElementLocated(
	                    By.id("twotabsearchtextbox")
	                )
	            );

	            searchBox.sendKeys(productName);

	            // Click Search
	            driver.findElement(
	                By.id("nav-search-submit-button")
	            ).click();

	            System.out.println(
	                "Searched product on Amazon: " + productName
	            );

	        } catch (Exception e) {

	            e.printStackTrace();

	        } finally {

	            driver.quit();

	}

	}
}
	
