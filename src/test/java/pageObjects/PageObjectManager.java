package pageObjects;

import org.openqa.selenium.WebDriver;

public class PageObjectManager {
	WebDriver driver;
	public HeaderSection headerSection;
	public Homepage homepage;
	public LoginPage loginPage;
	public SearchResultsPage searchResultsPage;

	public PageObjectManager(WebDriver driver) {
		this.driver = driver;
	}

	public HeaderSection getHeaderSection() {

		headerSection = new HeaderSection(driver);
		return headerSection;
	}
	
	public Homepage getHomepage() {
		homepage = new Homepage(driver);
		return homepage;
	}
	
	public LoginPage getLoginPage() {
		loginPage = new LoginPage(driver);
		return loginPage;
	}
	
	public SearchResultsPage getSearchResultsPage() {
		searchResultsPage = new SearchResultsPage(driver);
		return searchResultsPage;
	}
}
