package LEARN_WEB_ELEMENT_METHODS;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org. openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class LearnClear {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://in.bookmyshow.com");


		        Thread.sleep(3000);

		        WebElement searchBox = driver.findElement(By.xpath("//input[@placeholder]"));

		        searchBox.sendKeys("Jailer");

		        Thread.sleep(2000);

		        driver.findElement(By.xpath("//*[contains(text(),'Jailer')]")).click();

		        Thread.sleep(2000);

		        WebElement ratings = driver.findElement( By.xpath("//*[contains(text(),'Ratings')]"));

		        String text = ratings.getText();

		        System.out.println(text);

		        driver.quit();
	}
}
