package Annotation;

import org.testng.Reporter;
import org.testng.annotations.Test;
import org.testng.internal.BaseClassFinder;

public class AddToCartModule extends BaseClass{ 
	@Test(priority = 0)
	public void addProduct() {
		Reporter.log("Add Product", true);
	}
	@Test(priority = 2)
	public void removeProduct() {
		Reporter.log("Remove Product", true);
	}
	@Test(priority = 1)
	public void moveToWishlist() {
		Reporter.log("Move Product to Wishlist", true);
	}
}
	


