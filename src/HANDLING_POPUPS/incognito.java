package HANDLING_POPUPS;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class incognito {
public static void main(String[] args) {
	ChromeOptions opts=new ChromeOptions();
	opts.addArguments("--incognito");

	opts.addArguments("--disable-notifications", "--start-maximized");

	WebDriver driver = new ChromeDriver(opts);

	// driver.manage().window().maximize();

	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

	driver.get("https://www.yatra.com/");

	System.out.println(driver.getTitle());
}
}

