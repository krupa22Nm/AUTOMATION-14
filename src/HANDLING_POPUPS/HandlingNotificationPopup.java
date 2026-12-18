package HANDLING_POPUPS;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class HandlingNotificationPopup {

	public static void main(String[] args) {
		ChromeOptions opts=new ChromeOptions();
		opts.addArguments("--disable-notifications");
        opts.addArguments("--start-maximized");
        opts.addArguments("--incognito");

        WebDriver driver = new ChromeDriver(opts);

        driver.get("https://www.yatra.com/");

        System.out.println(driver.getTitle());


	}

}
