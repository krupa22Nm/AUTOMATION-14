package LEARN_WEB_ELEMENT_METHODS;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class facebooktext {
	public static void main(String[] args) {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://www.facebook.com/");
	WebElement login=driver.findElement(By.xpath("//button[@name='login']"));

    String tagName = login.getTagName();
    String text = login.getText();
    String value = login.getAttribute("class");
    String color = login.getCssValue("color");

    System.out.println("Tagname of the element:" + tagName);
    System.out.println("Tag Text of the element:" + text);
    System.out.println("Attribute value of the element:" + value);
    System.out.println("Css value of the element:" + color);

    driver.quit();
	}
}