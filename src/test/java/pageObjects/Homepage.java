package pageObjects;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Homepage {

	public WebDriver driver;

	public Homepage(WebDriver driver) {
		this.driver = driver;
	}

	// Page locators

	private By banner = By.xpath("//img[@class='enhanced-image' and @alt='Alternative text is unavailable.']");
	private By mainNavigation = By.xpath("//ul[@class='navbar-nav main-navigation-list']/li");
	private By logo = By.xpath("//a[@class='logo']");
	private By featureProductsTitle = By.xpath("//div/h2[text()='Featured Products']");

	// Page Actions
	public String getHomepageTitle() {
		return driver.getTitle();
	}

	public boolean getBanner() {
		return driver.findElement(banner).isDisplayed();
	}

	public boolean getMainNavigationLink() {
		return driver.findElement(mainNavigation).isDisplayed();
	}

	public boolean getLogo() {
		return driver.findElement(logo).isDisplayed();
	}

	public boolean getFeatureProducts() {
		return driver.findElement(featureProductsTitle).isDisplayed();

	}

}
