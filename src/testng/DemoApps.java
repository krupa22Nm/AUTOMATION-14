package testng;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class DemoApps {
	@Test
	public void combination() {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://demoapps.qspiders.com/");
		String actualTitle = driver.getTitle();
		boolean expectedTitle = actualTitle.contains("DemoApps");
		Assert.assertTrue(expectedTitle);
		driver.findElement(By.xpath("//p[text()='UI Testing Concepts']")).click();
		
		String actualUrl = driver.getCurrentUrl();
		boolean expectedUrl = actualUrl.contains("ui");
		Assert.assertTrue(expectedUrl);
		
		driver.findElement(By.xpath("//li[text()='Disabled']")).click();
		boolean nameTxtField = driver.findElement(By.name("name")).isEnabled();
		SoftAssert s = new SoftAssert();
		s.assertFalse(nameTxtField);
		
		driver.findElement(By.xpath("//a[contains(@class,'poppins text-[12px]')]")).click();
		String actualUrlLogin = driver.getCurrentUrl();
		boolean expectedUrlLogin = actualUrlLogin.contains("login");
		s.assertTrue(expectedUrlLogin);
		driver.quit();
		s.assertAll();
	}
}


