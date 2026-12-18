package HandlingJSExecution;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class JavaScrpitMethods {

	public static void main(String[] args) throws InterruptedException {
		ChromeOptions opts = new ChromeOptions();
		opts.addArguments("--disable-notifications");
		WebDriver driver=new ChromeDriver(opts);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("file:///C:/Users/domin/OneDrive/Desktop/signup.html");
		driver.findElement(By.id("username")).sendKeys("Krupa");
		JavascriptExecutor js = (JavascriptExecutor)driver;Thread.sleep(1000);
		
		js.executeScript("document.getElementById('password').value='Lanka'");Thread.sleep(1000);//send values to disabled element
		
		js.executeScript("document.getElementById('username').value=''");Thread.sleep(1000);//clear the value
		
		WebElement pwd = driver.findElement(By.id("password"));
		js.executeScript("arguments[0].removeAttribute('disabled');",pwd);Thread.sleep(1000);//making element enable
		
		driver.navigate().to("https://www.selenium.dev/");
		WebElement github = driver.findElement(By.xpath("//strong[text()='View on GitHub']"));
		js.executeScript("arguments[0].scrollIntoView(true);",github);//scroll till required element
		
		WebElement downloads = driver.findElement(By.xpath("//span[text()='Downloads']"));
		js.executeScript("arguments[0].click();",downloads);Thread.sleep(1000);//click element
		
		js.executeScript("window.scrollBy(0,500);");Thread.sleep(1000);//scroll by amount of pixel
		
		js.executeScript("window.scrollTo(0,document.body.scrollHeight);");Thread.sleep(1000);//scroll till last pixel
		
		System.out.println(js.executeScript("return document.title"));;Thread.sleep(1000);//get the title 
		
		System.out.println(js.executeScript("return document.URL"));;Thread.sleep(1000);//get the current URL
		driver.quit();

	}

}
