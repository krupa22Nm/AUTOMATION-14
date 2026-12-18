package HANDLINGFRAMES;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class handlingNestedFrames {

	public static void main(String[] args)throws InterruptedException{
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.get("https://demoapps.qspiders.com/");
        driver.findElement(By.xpath("//*[text()='UI Testing Concepts']")).click();
        driver.findElement(By.xpath("//*[text()='Frames']")).click();
        driver.findElement(By.xpath("//*[text()='iframes']")).click();
        driver.findElement(By.xpath("//*[text()='Nested iframe']")).click();
        Thread.sleep(2000);
        driver.switchTo().frame(0);
        String email = driver.findElement(By.xpath("//*[text()='Admin@gmail.com']")).getText();
        String pass = driver.findElement(By.xpath("(//*[text()='Admin@1234'])[1]")).getText();
        String cnfrmpass = driver.findElement(By.xpath("(//*[text()='Admin@1234'])[2]")).getText();
        driver.switchTo().frame(0);
        driver.findElement(By.id("email")).sendKeys(email);
        driver.findElement(By.id("password")).sendKeys(pass);
        driver.findElement(By.id("confirm-password")).sendKeys(cnfrmpass);
        driver.quit();
}

}
