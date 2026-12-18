package Learn_Testing;

import java.io.File;
import java.io.IOException;
import java.time.Duration;


import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.annotations.Test;

public class spotify {
	@Test
	public void elementscreenshot() throws InterruptedException, IOException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://open.spotify.com/");
		WebElement song = driver.findElement(By.xpath("(//div[contains(@aria-labelledby,'card-title')])[3]"));
		Thread.sleep(2000);
		File src = song.getScreenshotAs(OutputType.FILE);
		File dest = new File("./screenshots/spotify.png");
		FileHandler.copy(src, dest);
		driver.quit();
	}
    }



