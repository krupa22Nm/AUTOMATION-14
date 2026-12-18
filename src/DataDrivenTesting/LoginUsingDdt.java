package DataDrivenTesting;




	import java.time.Duration;

	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.testng.annotations.Parameters;
	import org.testng.annotations.Test;

	
	   public class LoginUsingDdt {
	    @Parameters({"email", "password"})
	    @Test
	    public void login(String email, String password) {

	        WebDriver driver = new ChromeDriver();

	        driver.manage().window().maximize();

	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

	        driver.get("https://demowebshop.tricentis.com");

	        driver.findElement(By.linkText("Log in")).click();

	        driver.findElement(By.id("Email")).sendKeys(email);

	        driver.findElement(By.id("Password")).sendKeys(password);

}
	   }
