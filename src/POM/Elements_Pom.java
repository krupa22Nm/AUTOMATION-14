package POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Elements_Pom {
		@FindBy(id = "First Name")
		private Elements_Pom firstNameTxtBox;
		@FindBy(name = "Last Name")
		private WebElement lastNameTxtBox;
		@FindBy(xpath = "//input[@value='FEMALE']")
		private WebElement femaleRadio;
		@FindBy(id = "Male")
		private WebElement maleRadio;
		@FindBy(id = "Other")
		private WebElement otherRadio;
		@FindBy(name = "Phone Number")
		private WebElement phoneTxtBox;
		@FindBy(id = "Email Address")
		private WebElement emailTxtBox;
		@FindBy(name = "password")
		private WebElement pwdTxtBox;
		@FindBy(id="Confirm Password")
		private WebElement conPwdTxtBox;
		@FindBy(xpath = "//input[@type='checkbox']")
		private WebElement TermsAnsConcheckBox;
		@FindBy(name = "Register")
		private WebElement regBox;
		@FindBy(name = "addToCart")
		private WebElement addToCartBtn;
		@FindBy(xpath = "//a[@id='cart']")
		private WebElement cartIcon;
		@FindBy(xpath = "//button[@id='buynow_fl']")
		private WebElement buyNowBtn;
		@FindBy(xpath = "(//button[@type='button'])[2]")
		private WebElement removeCartBtn;
		@FindBy(id = "search")
		private WebElement searchTxtBox;
		@FindBy(xpath = "//*[@name='searchBtn']")
		private WebElement searchBtn;
		@FindBy(xpath = "//button[@aria-label='Account settings']")
		private WebElement AccSettingBtn;
		@FindBy(xpath = "//li[text()='Wish List']")
		private WebElement wishListLink;
		@FindBy(xpath = "//li[text()='Logout']")
		private WebElement logOutBtn;
		
		public Elements_Pom(WebDriver driver) {
			PageFactory.initElements(driver, this);
		}

		public WebElement getFirstNameTxtBox() {
			return (WebElement) firstNameTxtBox;
		}

		public WebElement getLastNameTxtBox() {
			return lastNameTxtBox;
		}

		public WebElement getFemaleRadio() {
			return femaleRadio;
		}

		public WebElement getMaleRadio() {
			return maleRadio;
		}

		public WebElement getOtherRadio() {
			return otherRadio;
		}

		public WebElement getPhoneTxtBox() {
			return phoneTxtBox;
		}

		public WebElement getEmailTxtBox() {
			return emailTxtBox;
		}

		public WebElement getPwdTxtBox() {
			return pwdTxtBox;
		}

		public WebElement getConPwdTxtBox() {
			return conPwdTxtBox;
		}

		public WebElement getTermsAnsConcheckBox() {
			return TermsAnsConcheckBox;
		}

		public WebElement getRegBox() {
			return regBox;
		}

		public WebElement getAddToCartBtn() {
			return addToCartBtn;
		}

		public WebElement getCartIcon() {
			return cartIcon;
		}

		public WebElement getBuyNowBtn() {
			return buyNowBtn;
		}

		public WebElement getRemoveCartBtn() {
			return removeCartBtn;
		}

		public WebElement getSearchTxtBox() {
			return searchTxtBox;
		}

		public WebElement getSearchBtn() {
			return searchBtn;
		}

		public WebElement getAccSettingBtn() {
			return AccSettingBtn;
		}

		public WebElement getWishListLink() {
			return wishListLink;
		}

		public WebElement getLogOutBtn() {
			return logOutBtn;
		}
	}


