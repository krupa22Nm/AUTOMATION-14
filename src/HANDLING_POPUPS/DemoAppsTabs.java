package HANDLING_POPUPS;

import java.util.Scanner;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DemoAppsTabs {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		Scanner sc = new Scanner(System.in);

        try {
            driver.manage().window().maximize();

            // Open DemoApps
            driver.get("https://demoapps.qspiders.com/");

            // Store parent window
            String parentWindow = driver.getWindowHandle();

            // Enter product name
            System.out.println("Enter product name:");
            String product = sc.nextLine();

            // Find and click Add to Cart
            WebElement addToCart = driver.findElement(
                By.xpath("//button[contains(translate(.,'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'add to cart')]")
            );

            addToCart.click();

            // Get all window handles
            Set<String> allWindows = driver.getWindowHandles();

            // Close all windows except parent
            for (String window : allWindows) {

                if (!window.equals(parentWindow)) {
                    driver.switchTo().window(window);
                    driver.close();
                }
            }

            // Switch back to parent window
            driver.switchTo().window(parentWindow);

            System.out.println("Parent tab is active.");

        } finally {
            sc.close();
            driver.quit();
        }
	}

}
