package HANDLINGFRAMES;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class handlingDefault {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.get("https://demoapps.qspiders.com/");
        driver.findElement(By.xpath("//p[text()='UI Testing Concepts']")).click();
        driver.findElement(By.xpath("//section[text()='Frames']")).click();
        driver.findElement(By.xpath("//section[text()='iframes']")).click();
        driver.findElement(By.xpath("//a[text()='Default']")).click();
        driver.switchTo().frame(0);
        driver.findElement(By.id("username")).sendKeys("Krupa");
        driver.findElement(By.id("password")).sendKeys("12345");
        driver.quit();
}

}
