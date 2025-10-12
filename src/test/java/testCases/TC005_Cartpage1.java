package testCases;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.CartPage;
import testBase.BaseClass;

public class TC005_Cartpage1 extends BaseClass {
	@Test(groups = {"Sanity","Master"})
	public void printAllTableElements() {

		logger.info("*** Starting the cartPageTestCase 005***");
		try {
			
			CartPage cPage = new CartPage(driver);
			
			//click on the cart element from home
			cPage.clickCartIcon();
			//waiting for the cart page to display		
			setUpwait(10).until(ExpectedConditions.visibilityOf(cPage.getCartHomePageElement()));
			//print the cart items in the table
			cPage.printTableDataElements();
			

		} catch (Exception e) {
			Assert.fail(e.getMessage());
		}
	}
}
