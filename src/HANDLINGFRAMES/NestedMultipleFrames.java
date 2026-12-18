package HANDLINGFRAMES;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class NestedMultipleFrames {

	public static void main(String[] args)throws InterruptedException{
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://demoapps.qspiders.com/");
		driver.findElement(By.xpath("//*[text()='UI Testing Concepts']")).click();
        driver.findElement(By.xpath("//section[text()='Web Elements']")).click();
        driver.findElement(By.xpath("//section[text()='Frames']")).click();
        driver.findElement(By.xpath("//section[text()='iframes']")).click();

        driver.findElement(By.xpath("//a[text()='Nested with Multiple iframe']")).click();
        Thread.sleep(1000);

        driver.switchTo().frame(0);
        Thread.sleep(1000);

        String gmail = driver.findElement(By.xpath("//p[@class='para']")).getText();

        String pwd = driver.findElement(By.xpath("(//p[@class='para'])[2]")).getText();

        String confpwd = driver.findElement(By.xpath("(//p[@class='para'])[3]")).getText();
        Thread.sleep(1000);

        driver.switchTo().frame(0);
        Thread.sleep(1000);

        driver.switchTo().frame(0);
        Thread.sleep(1000);

        driver.findElement(By.id("email")).sendKeys(gmail);

        driver.switchTo().parentFrame();

        driver.switchTo().frame(1);
        Thread.sleep(1000);

        driver.findElement(By.id("password")).sendKeys(pwd);

        driver.switchTo().parentFrame();

        driver.switchTo().frame(2);
        Thread.sleep(1000);

        driver.findElement(By.id("confirm")).sendKeys(confpwd);
        Thread.sleep(3000);
        driver.quit();


	}

}
