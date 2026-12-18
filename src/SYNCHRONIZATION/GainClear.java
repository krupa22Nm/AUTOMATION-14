package SYNCHRONIZATION;


	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.openqa.selenium.support.ui.ExpectedConditions;
	import org.openqa.selenium.support.ui.WebDriverWait;
	import java.time.Duration;

	public class BookMyShow
	{
	    public static void main(String[] args) throws InterruptedException
	    {
	        WebDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();

	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

	        driver.get("https://in.bookmyshow.com/explore/home/bengaluru");

	        WebElement search = wait.until(
	            ExpectedConditions.elementToBeClickable(
	                By.xpath("//*[contains(text(),'Search for Movies')]")
	            )
	        );
	        search.click();

	        WebElement searchBox = wait.until(
	            ExpectedConditions.visibilityOfElementLocated(
	                By.xpath("//input[contains(@placeholder,'Search')]")
	            )
	        );

	        searchBox.sendKeys("Jailer");

	        WebElement movie = wait.until(
	            ExpectedConditions.elementToBeClickable(
	                By.xpath("//*[contains(text(),'Jailer')]")
	            )
	        );
	        movie.click();

	        Thread.sleep(2000);

	        WebElement ratings = wait.until(
	            ExpectedConditions.presenceOfElementLocated(
	                By.xpath("//*[contains(text(),'Ratings & Reviews')]")
	            )
	        );

	        System.out.println(ratings.getText());

	        driver.quit();
	    }
	}
