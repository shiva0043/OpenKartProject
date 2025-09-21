package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage{

	
	public HomePage(WebDriver driver)
	{
		super(driver);
	}
	
@FindBy(xpath="//div[@id='top-links']/descendant::li[2]/child::a") 
WebElement lnkMyaccount;

@FindBy(xpath="//a[text()='Register']") 
WebElement lnkRegister;

@FindBy(linkText = "Login")   // Login link added in step5
WebElement linkLogin;

@FindBy(xpath = "//*[@id=\"search\"]/input")
WebElement searchBox;

@FindBy(xpath = "//*[@id=\"search\"]/span/button")
WebElement searchButton;


public void clickMyAccount()
{
	lnkMyaccount.click();
}

public void clickRegister()
{
	lnkRegister.click();
}

public void clickLogin()
{
	linkLogin.click();
}

public void clickSearchTab() {
	searchBox.click();
}

public void clickSearchButton() {
	searchButton.click();
}


}
