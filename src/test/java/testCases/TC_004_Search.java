package testCases;

import java.time.Duration;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.devtools.v122.runtime.model.ExceptionThrown;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import pageObjects.SearchPage;
import testBase.BaseClass;

public class TC_004_Search extends BaseClass {
// implement later.
	
	WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
//	
//	@Test(groups={"Sanity","Master"})
//	public void verify_login()
//	{
//		logger.info("****** Startign TC_002_LoginTest *****");
//		
//		try
//		{
//		//HomePage
//		HomePage hp=new HomePage(driver);
//		hp.clickMyAccount();
//		hp.clickLogin();
//	
//		//Login
//		LoginPage lp=new LoginPage(driver);
//		lp.setEmail(p.getProperty("email"));
//		lp.setPassword(p.getProperty("password"));
//		lp.clickLogin();
//		
//		//MyAccount
//		MyAccountPage macc=new MyAccountPage(driver);
//		boolean targetPage=macc.isMyAccountPageExists();
//		
//		Assert.assertTrue(targetPage);//Assert.assertEquals(targetPage, true,"Login failed");
//		}
//		catch(Exception e)
//		{
//			Assert.fail();
//		}
//		logger.info("****** Finished TC_002_LoginTest *****");
//	}
//	
	@Test
	public void searchwithValidProduct() {
		//logging the start
		logger.info("**** TC004 search started ****");
		
		try {
			
			//clicking the search button from home page
			SearchPage sp = new SearchPage(driver);
			sp.clickHomeSearch();
			
			wait.until(ExpectedConditions.visibilityOf(sp.inputSearchBoxAppeared()));
			
			//sending the search input
			sp.sendSearchInput("MacBook");
			sp.clickSearchButton();
			
			//check whether the search items displayed
			if(sp.checkListButton()) {
				
				int prodcutCompareCount = 0;
				int noOfItemfound = sp.getProductList().size();

				for(WebElement prodElement:sp.getProductList()) {
					if(prodElement.getText().toLowerCase().contains("macbook")) {
						prodcutCompareCount++;
					}
				}
				
				
				Assert.assertTrue(prodcutCompareCount==noOfItemfound, "Product listing has other elements");
				logger.info("** Product listing has elements other than search **");
			}
			else {
				Assert.fail("No result displayed for the search");
				logger.info("** No items displayed as search result **");
			}
			
			
			
		}
		catch (Exception e) {
			Assert.fail(e.getMessage());
		}
		
		logger.info("**** TC004 search finished ****");
		
		
	}
}
