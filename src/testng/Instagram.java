package testng;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class Instagram {
	@Test
	public void verifyTitle() {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://www.instagram.com/");
		String actualTitle = driver.getTitle();
		String expectedTitle = "Instagram";
		Assert.assertEquals(actualTitle, expectedTitle);
		driver.quit();
	}
		@Test
		public void verifyUrl() {
			WebDriver driver = new ChromeDriver();
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
			driver.get("https://www.instagram.com/");
			String actualUrl = driver.getCurrentUrl();
			String expectedUrl = "https://www.instagra.com/";
			SoftAssert s = new SoftAssert();
			s.assertEquals(actualUrl, expectedUrl);
			driver.quit();
			s.assertAll();

	
		}
}



	
		
		
