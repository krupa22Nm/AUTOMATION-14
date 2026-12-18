package Annotation;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class PaymentModule extends BaseClass{
	@Test
	public void cashOnDelivery() {
		Reporter.log("Cash On Delivery", true);
	}
	@Test
	public void netBanking() {
		Reporter.log("Net Banking", true);
	}
	@Test
	public void Emi() {
		Reporter.log("EMI", true);
	}

	}


