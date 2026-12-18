package DataDrivenTesting;


	import java.time.Duration;

	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.testng.annotations.DataProvider;
	import org.testng.annotations.Test;

	public class Login {

	    @DataProvider(name = "getData")
	    public Object[][] getData() {

	        Object[][] data = {
	            {"bhoomika2018@gmail.com", "12345678"},
	            {"amit8867@gmail.com", "12345678"},
	            {"jerry2018@gmail.com", "12345678"},
	            {"ruthikakrishnakumar@gmail.com", "Ruthika@2004"},
	            {"Virat@rcb.com", "AnushkaSharma"}
	        };

	        return data;
	    }

	    @Test(dataProvider = "getData")
	    public void login(String email, String pwd) {

	        WebDriver driver = new ChromeDriver();

	        driver.manage().window().maximize();

	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

	        driver.get("https://demowebshop.tricentis.com");

	        driver.findElement(By.linkText("Log in")).click();

	        driver.findElement(By.id("Email")).sendKeys(email);

	        driver.findElement(By.id("Password")).sendKeys(pwd);

	    }
	}

