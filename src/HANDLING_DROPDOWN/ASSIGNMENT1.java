package HANDLING_DROPDOWN;

import java.time.Duration;
import java.util.List;
import java.lang.foreign.Linker.Option;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class ASSIGNMENT1 {

	public static void main(String[] args) throws InterruptedException{
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("file:///C:/Users/domin/OneDrive/Desktop/desktop.html");
		WebElement player=driver.findElement(By.id("player"));
		Select s=new Select(player);
		List<WebElement>allOptions = s.getOptions();

for (int i = 0; i < allOptions.size(); i++) {
    s.selectByIndex(i);
    Thread.sleep(1000);
}

for (int i = allOptions.size() - 1; i >= 0; i--) {
    Thread.sleep(1000);
    s.deselectByIndex(i);
    Thread.sleep(1000);
}

driver.quit();
		
		
		
		
		
		
	}
}
		


