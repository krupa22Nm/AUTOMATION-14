package LEARN_WEB_ELEMENT_METHODS;

import java.awt.Rectangle;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DemoWebShop {
public static void main(String[] args) {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://demowebshop.tricentis.com/");
	driver.findElement(By.xpath("//a[text()='Login']")).click();
	WebElement emailTbx=driver.findElement(By.xpath("//label[text()='Email:']/..input"));
	Dimension  size=emailTbx.getSize();
	int height =size.getHeight();
	int width  =size.getWidth();
	Point location= emailTbx.getLocation();
	int xAxis= location.getX();
	int yAxis= location.getY();
	Rectangle rect = emailTbx.getRect();
	int h1=rect.height;
	int w1=rect.width;
	int x1=rect.x;
	int y1=rect.y;
	WebElement password=driver.findElement(By.xpath("//label[text()='Password:']/..input"));
	int h2=rect1.height;
	int w2=rect1.width;
	int x2=rect1.x;
	int y2=rect1.y;
	if(h1==h2) && x1==x2){
		System.out.println("height, width and x are matching");
	}
	else
	{
		System.out.println("allignment not matching");
	}
	driver.quit();
	
	
	
	
	
	
	
	
	
}
}
