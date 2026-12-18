package Annotation;



	import java.time.Duration;

	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.testng.Reporter;
	import org.testng.annotations.AfterMethod;
	import org.testng.annotations.AfterTest;
	import org.testng.annotations.BeforeMethod;
	import org.testng.annotations.BeforeTest;


	public class base_class {

	    public static WebDriver driver;

	    @BeforeTest
	    public void openBrowser() {

	        driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	        driver.get("https://demowebshop.tricentis.com/");

	        Reporter.log("Open Browser", true);
	    }

	    @BeforeMethod
	    public void login() {

	        driver.findElement(By.className("ico-login")).click();

	        driver.findElement(By.className("email"))
	              .sendKeys("krupalanka@gmail.com");

	        driver.findElement(By.className("password"))
	              .sendKeys("12345678");

	        driver.findElement(By.className("login-button")).click();

	        Reporter.log("Login", true);
	    }

	    @AfterMethod
	    public void logout() {

	        driver.findElement(By.className("ico-logout")).click();

	        Reporter.log("Logout", true);
	    }

	    @AfterTest
	    public void closeBrowser() {

	        driver.quit();
	    }
	}


