package Annotation;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

	@Listeners(basics.ListenerImplementation.class)
	public class CartModule extends BaseClass {

	    @Test
	    public void addToCart() {

	        driver.findElement(By.id("small-searchterms"))
	              .sendKeys("Smartphone", Keys.ENTER);

	        driver.findElement(By.xpath("//a[text()='Smartphone']")).click();

	        // driver.findElement(By.xpath("//input[@value='Add to cart']")).click();

	        driver.findElement(By.id("topcartlink")).click();

	        boolean res = driver.findElement(By.className("product-name")).isDisplayed();

	        Assert.assertTrue(res);

	        Reporter.log("addToCart", true);
	    }

	    @Test(dependsOnMethods = "addToCart")
	    public void removeFromCart() {

	        driver.findElement(By.id("topcartlink")).click();

	        driver.findElement(By.name("removefromcart")).click();

	        driver.findElement(By.name("updatecart")).click();

	        Reporter.log("removeFromCart", true);
	    }

	    @Test
	    public void moveToWishlist() {

	        Assert.fail();

	        Reporter.log("moveToWishlist", true);
	    }
	}





