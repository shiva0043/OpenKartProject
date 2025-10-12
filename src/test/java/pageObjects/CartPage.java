package pageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class CartPage extends BasePage{
	
	public CartPage(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(xpath = "//a[contains(@title,\"Shopping Cart\")]")
	WebElement cartIconHomeElement;
	
	@FindBy(xpath = "//a[contains(text(),'Shopping Cart')]")
	WebElement shoppingCartPage;
	
	@FindBy(xpath = "//div[@class=\"table-responsive\"]//table")
	WebElement cartTable;
	
	
	//Entering the cart home page
	public void clickCartIcon() {
		cartIconHomeElement.click();
	} 
	
	public WebElement getCartHomePageElement() {
		return shoppingCartPage;
	}
	
	//get all the row elements in the cart table
	public List<WebElement> tableRowElement(){
		return cartTable.findElements(By.tagName("tr"));
	}
	
	//get all the td elements from the table row
	public void printTableDataElements(){
		
		for(WebElement element: tableRowElement()) {
			List<WebElement> tDataElement = element.findElements(By.tagName("td"));
			//iterating through the tdelement
			for(WebElement ele1:tDataElement) {
				System.out.print(ele1.getText());
				if(tDataElement.indexOf(ele1)<tDataElement.size()) {
					System.out.print(" ");
				}
			}
			//printing a new line after printing a row
			System.out.println();
		}
	}
}
