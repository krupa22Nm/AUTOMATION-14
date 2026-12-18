package HANDLING_POPUPS;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlertWithTextBox {
	public static void main(String[] args)throws InterruptedException{
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.get("https://demo.automationtesting.in/Alerts.html");
        Thread.sleep(1000);
        driver.findElement(By.xpath("//a[contains(.,'Alert with Textbox')]")).click();
        Thread.sleep(1000);
        driver.findElement(By.xpath("//button[@class='btn btn-info']")).click();
        Thread.sleep(1000);

        Alert a = driver.switchTo().alert();

        a.sendKeys("Krupa");
        a.accept();

        Thread.sleep(1000);

        String message = driver.findElement(By.id("demo1")).getText();
        System.out.println(message);

        driver.quit();

		
	}

}
