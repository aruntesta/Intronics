package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import utils.GenericUtils;

public class SearchResultsPage {
	private WebDriver driver;
	private GenericUtils explicityWait;

	
	//Page Locators
	private By searchResultProduct = By.xpath("(//div[@class='product-list row']//ish-product-tile//ish-product-name)[1]");

	public SearchResultsPage(WebDriver driver) {
		this.driver = driver;
		this.explicityWait = new GenericUtils(driver);
	}
	
	//Page Actions
	
	public String getSearchResultProduct() {
		return driver.findElement(searchResultProduct).getText();
	}
 
	
	
}
