package HANDLING_POPUPS;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class FileUploadPopup {

	public static void main(String[] args)throws InterruptedException{
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://demoapps.qspiders.com/");
		driver.findElement(By.xpath("//*[text()='UI Testing Concepts']")).click();
        Thread.sleep(1000);

        driver.findElement(By.xpath("//*[text()='Popups']")).click();
        Thread.sleep(1000);

        driver.findElement(By.xpath("//section[text()='File Uploads']")).click();
        Thread.sleep(1000);

        driver.findElement(By.id("fullName")).sendKeys("Krupa");
        Thread.sleep(1000);

        driver.findElement(By.id("emailId")).sendKeys("krupa12345@gmail.com");
        Thread.sleep(1000);

        driver.findElement(By.id("password")).sendKeys("krupa@2222");
        Thread.sleep(1000);

        driver.findElement(By.id("mobile")).sendKeys("7032562029");
        Thread.sleep(1000);

        WebElement cityName = driver.findElement(By.id("city"));
        Select s = new Select(cityName);
        s.selectByValue("bg");
        Thread.sleep(1000);

        driver.findElement(By.xpath("//input[@type='file']"))
        .sendKeys("C:\\Users\\ELCOT\\Desktop\\Krupa resume.pdf");
        Thread.sleep(1000);
        WebElement skill = driver.findElement(
                By.xpath("//label[text()='Enter your skills']"));

        Select s1 = new Select(skill);
        Thread.sleep(1000);

        s1.selectByIndex(0);
        Thread.sleep(1000);

        s1.selectByValue("CSS");
        Thread.sleep(1000);

        s1.selectByVisibleText("Javascript");
        Thread.sleep(1000);

        driver.findElement(By.id("alert")).click();
        Thread.sleep(1000);

        driver.findElement(By.xpath("//button[text()='Create Profile']")).click();

        driver.quit();

	}

}

