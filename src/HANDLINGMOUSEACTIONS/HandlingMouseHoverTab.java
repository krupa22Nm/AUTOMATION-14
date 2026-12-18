package HANDLINGMOUSEACTIONS;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HandlingMouseHoverTab {

	public static void main(String[] args)throws InterruptedException{
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

		driver.get("https://demoapps.qspiders.com/");
		// Click UI Testing Concepts
        wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//*[contains(text(),'UI Testing Concepts')]")
        )).click();

        // Click Mouse Actions
        wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//*[normalize-space()='Mouse Actions']")
        )).click();

        // Click Mouse Hover
        wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//*[normalize-space()='Mouse Hover']")
        )).click();

        // Click Tab
        wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//*[normalize-space()='Tab']")
        )).click();

        Thread.sleep(3000);

        // Print page details
        System.out.println("Page Title: " + driver.getTitle());
        System.out.println("Current URL: " + driver.getCurrentUrl());

        // Check available elements
        System.out.println("Men count: " +
            driver.findElements(By.xpath(
                "//*[contains(normalize-space(.),'Men')]")).size());

        System.out.println("Top Wear count: " +
            driver.findElements(By.xpath(
                "//*[contains(normalize-space(.),'Top Wear')]")).size());

        System.out.println("T-shirts count: " +
            driver.findElements(By.xpath(
                "//*[contains(normalize-space(.),'T-shirts')]")).size());

        // Create Actions class
        Actions a = new Actions(driver);

        // Mouse hover on Men
        WebElement men = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//*[normalize-space()='Men']")
            )
        );

        a.moveToElement(men).perform();

        // Mouse hover on Top Wear
        WebElement topWear = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//*[normalize-space()='Top Wear']")
            )
        );

        a.moveToElement(topWear).perform();

        // Click on T-shirts
        WebElement tshirts = wait.until(
            ExpectedConditions.elementToBeClickable(
                By.xpath("//*[contains(normalize-space(.),'T-shirts')]")
            )
        );

        tshirts.click();

        // Click on 10% or more
        WebElement discount = wait.until(
            ExpectedConditions.elementToBeClickable(
                By.xpath("//*[contains(normalize-space(.),'10% or more')]")
            )
        );

        discount.click();

        Thread.sleep(2000);

        driver.quit();
    }
		

	}



