package HANDLINGMOUSEACTIONS;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class HandlingRightClick {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(6));
		driver.get("https://demoapps.qspiders.com/");

        driver.findElement(By.xpath("//*[text()='UI Testing Concepts']")).click();

        driver.findElement(By.xpath("//section[text()='Button']")).click();

        driver.findElement(By.xpath("//a[text()='Right Click']")).click();

        WebElement element = driver.findElement(
                By.xpath("//button[text()='Right Click']"));

        Actions a = new Actions(driver);

        // Right Click
        a.contextClick(element).perform();

        // Click Yes option
        WebElement yes = driver.findElement(
                By.xpath("//div[text()='Yes']"));

        a.click(yes).perform();

        driver.quit();

	}
 
}
