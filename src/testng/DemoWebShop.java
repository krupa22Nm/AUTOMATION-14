package testng;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class DemoWebShop {
	@Test
	public void register() {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://demowebshop.tricentis.com/");
		driver.findElement(By.xpath("//a[text()='Register']")).click();
		driver.findElement(By.xpath("//input[@id='gender-female']")).click();
		driver.findElement(By.id("FirstName")).sendKeys("Krupa");
		driver.findElement(By.id("LastName")).sendKeys("Lanka");
		driver.findElement(By.name("Email")).sendKeys("krupalanka07@gmail.com");
		driver.findElement(By.id("Password")).sendKeys("15072007");
		driver.findElement(By.id("ConfirmPassword")).sendKeys("15072007");
		driver.findElement(By.xpath("//input[@id='register-button']")).click();
		WebElement regData = driver.findElement(By.xpath("//*[contains(text(),'Your registration completed')]"));
		String actualMessage = regData.getText();
		String expectedMessage = "Your registration completed";
		Assert.assertEquals(actualMessage, expectedMessage);
		driver.quit();
	}
	@Test(dependsOnMethods = "register")
	public void login() {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://demowebshop.tricentis.com/");
		driver.findElement(By.xpath("//a[text()='Log in']")).click();
		driver.findElement(By.name("Email")).sendKeys("krupalanka07@gmail.com");
		driver.findElement(By.id("Password")).sendKeys("15072007");
		driver.findElement(By.xpath("//input[@value='Log in']")).click();
		boolean logout = driver.findElement(By.xpath("//a[text()='Log out']")).isDisplayed();
		Assert.assertTrue(logout);
		driver.quit();
	}
}





