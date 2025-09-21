package pageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

public class SearchPage extends BasePage {
	
	//for managing the xpath dynamically we
	WebDriver driver;
	public List<WebElement> searchDDElement;

	//dynamic xpath for selecting any dropdown option
	public String xpathAnyOption = null;
	

	public SearchPage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
		this.driver = driver;
	}

	
	@FindBy(xpath = "//*[@id=\"input-search\"]")
	WebElement searchCriteriaBoxElement;

	@FindBy(xpath = "//*[@id=\"content\"]/div/div[2]/select")
	WebElement dropDownElementCategories;
	
	@FindBy(xpath = "//*[@id=\"search\"]/span/button")
	WebElement searchHomeButton;

	@FindBy(xpath = "//input[@id='button-search']")
	WebElement searchButton;
	
	@FindBy(xpath = "//*[@id=\"content\"]/div/div[3]/label/input")
	WebElement checkBoxSearchCategories;
	
	@FindBy(xpath = "//*[@id=\"description\"]")
	WebElement checkBoxProductDescription;
	
	@FindBy(xpath = "//*[@id=\"list-view\"]")
	WebElement listButtonElement;
	
	@FindBy(xpath = "//div[@class=\"product-thumb\"]//descendant::h4//child::a")
	List<WebElement> productListing;
	
//	Select selectOp = new Select(dropDownElementCategories);
	
	
	public List<WebElement> getProductList(){
		return productListing;
	}
	

	
	//click on the home button search
	public void clickHomeSearch() {
		searchHomeButton.click();
	}
	
	//return the the searchbox element
	public WebElement inputSearchBoxAppeared() {
		return searchCriteriaBoxElement;
	}
	
	//click the search button
	public void clickSearchButton() {
		searchButton.click();

	}
	
	//checking the listbutton is displayed
	public boolean checkListButton() {
		return listButtonElement.isDisplayed();
	}
	
	
	//entering the input in search box - full search page
	public void sendSearchInput(String productName) {
		searchCriteriaBoxElement.sendKeys(productName);
	}
	
	//dynamically passing the element value on selection category
//	public void selectOptionElement(String option) {
//		
//		if(option==null||option.isEmpty()) {
//			throw new IllegalArgumentException("Input string cannot be null or empty");
//		}
//		else {
//			xpathAnyOption="//select[@name=\"category_id\"]//child::option[contains(text(),"+option+")]";	
//		}
//		
//		
//	String optionText = driver.findElement(By.xpath(xpathAnyOption)).getText();
//	selectOp.selectByVisibleText(optionText);
//	
//	}
}
