package LEARN_WEB_ELEMENT_METHODS;

import java.awt.Dimension;
import org.openqa.selenium.By;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


		public class  Learntagtextattribute{

		    public static void main(String[] args) {

		        WebDriver driver = new ChromeDriver();

		        driver.manage().window().maximize();

		        driver.get("https://demowebshop.tricentis.com/");

		        driver.findElement(By.xpath("//a[text()='Log in']")).click();

		        WebElement emailTbx = driver.findElement(
		            By.xpath("//label[text()='Email:']/../input"));

		        Rectangle rect = emailTbx.getRect();

		        int h1 = rect.height;
		        int w1 = rect.width;
		        int x1 = rect.x;
		        int y1 = rect.y;

		        WebElement password = driver.findElement(
		            By.xpath("//label[text()='Password:']/../input"));

		        Rectangle rect1 = password.getRect();

		        int h2 = rect1.height;
		        int w2 = rect1.width;
		        int x2 = rect1.x;
		        int y2 = rect1.y;

		        if (h1 == h2 && w1 == w2 && x1 == x2) {
		            System.out.println("height, width and x are matching");
		        } else {
		            System.out.println("alignment not matching");
		        }

		        driver.quit();
		    }
		}