import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragandDrop {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://demo.automationtesting.in/Register.html");

        WebElement interactions = driver.findElement(
            By.xpath("//a[text()='Interactions']")
        );

        Actions a = new Actions(driver);

        a.moveToElement(interactions).perform();

        WebElement dragAndDrop = driver.findElement(
            By.xpath("//a[text()='Drag and Drop']")
        );

        a.moveToElement(dragAndDrop).perform();

        driver.findElement(
            By.xpath("//a[text()='Static ']")
        ).click();

        WebElement source1 = driver.findElement(By.id("angular"));

        WebElement source2 = driver.findElement(By.id("node"));

        WebElement droparea = driver.findElement(By.id("droparea"));

        a.dragAndDrop(source1, droparea).perform();

        a.clickAndHold(source2)
         .moveToElement(droparea)
         .release()
         .build()
         .perform();



	}

}
