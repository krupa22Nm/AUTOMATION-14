package HANDLINGMOUSEACTIONS;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MovetoElement {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://www.myntra.com/");
		WebElement women = driver.findElement(
	            By.xpath("(//a[text()='Women'])[1]")
	        );

	        Actions a = new Actions(driver);

	        a.moveToElement(women).perform();

	        driver.findElement(
	            By.xpath("//a[text()='Flats']")
	        ).click();

	        WebElement slider = driver.findElement(
	            By.id("rootRailThumbLeft")
	        );

	        a.clickAndHold(slider)
	         .moveByOffset(100, 0)
	         .release()
	         .build()
	         .perform();

	        WebElement page = driver.findElement(
	            By.xpath("//li[@class='pagination-disabled']")
	        );

	        a.scrollToElement(page).perform();

	        driver.findElement(
	            By.xpath("(//div[@class='product-productMetaInfo'])[50]")
	        ).click();

	        Set<String> li = driver.getWindowHandles();

	        for (String list : li) {
	            driver.switchTo().window(list);
	        }

	        String text = driver.findElement(
	            By.className("pdp-price")
	        ).getText();

	        System.out.println(text);
        
        
}
}