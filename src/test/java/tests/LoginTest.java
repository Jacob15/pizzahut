package tests;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.PopupPage;
import pages.SidesPage;
import pages.VoucherPopupPage;
import pages.CheckoutPage;
import pages.DealsPage;
import pages.DrinksPage;
import pages.LoginPage;
import utilities.ExcelUtility;

public class LoginTest extends BaseTest{
	@Test
	@Parameters({"location"})
	public void loginTest(@Optional("Kodungaiyur chennai")String location) throws IOException, InterruptedException{
		LoginPage login=new LoginPage(driver);
				
		PopupPage dashboard=new PopupPage(driver);
		Assert.assertTrue(dashboard.verifySuggestion());
		dashboard.userDeliveryLocation(location);
		DealsPage deals=new DealsPage(driver);
		Assert.assertTrue(deals.verifyDeals());
		deals.validateDealsAndNavigateSidePage();
		SidesPage side=new SidesPage(driver);
		Assert.assertTrue(side.verifySides());
		side.additemsAndcheckoutprice();
		DrinksPage drinks=new DrinksPage(driver);
		Assert.assertTrue(drinks.verifyDrinks());
		drinks.addtwoDrinksAndNavigatetoCheckout();
		CheckoutPage checkout=new CheckoutPage(driver);
		checkout.verifyUPIRadio();
		checkout.validatingUPIAndCash();
		checkout.enteringNameAndEmailAddress();
		VoucherPopupPage voucher=new VoucherPopupPage(driver);
		voucher.enterVoucherCode();
		voucher.errormessageValidation();
		Assert.assertTrue(voucher.verifyBasket());
		
	}
	
		
	}
	


