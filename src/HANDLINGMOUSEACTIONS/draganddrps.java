package HANDLINGMOUSEACTIONS;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class draganddrps {

	public static void main(String[] args)throws InterruptedException{
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://demoapps.qspiders.com/");

        driver.findElement(By.xpath("//p[text()='UI Testing Concepts']")).click();

        driver.findElement(By.xpath("//section[text()='Mouse Actions']")).click();

        driver.findElement(By.xpath("//section[text()='Mouse Hover']")).click();

        driver.findElement(By.xpath("//a[text()='Tab']")).click();

        WebElement men = driver.findElement(By.xpath("//li[text()='Men ']"));

        Actions a = new Actions(driver);

        a.moveToElement(men).perform();

        WebElement topWear = driver.findElement(By.xpath("(//span[@class='Dropdown'])[1]"));

        a.moveToElement(topWear).perform();

        WebElement menTshirt = driver.findElement(By.xpath("(//span[@class='Dropdown'])[2]"));

        a.moveToElement(menTshirt).perform();

        driver.findElement(By.xpath("(//li[text()='10% or more'])[1]")).click();

        Thread.sleep(2000);

        driver.quit();

	}

}
