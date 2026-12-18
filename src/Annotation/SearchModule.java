package Annotation;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class SearchModule extends BaseClass {
		@Test(priority = 0)
		public void searchProduct() {
			Reporter.log("Search Product", true);
		}
		@Test(priority = 1)
		public void enterProductName() {
			Reporter.log("Enter Product Name", true);
		}
		@Test(priority = 2)
		public void clickOnSearchIcon() {
			Reporter.log("Click Search Icon", true);
		}
	

	}


