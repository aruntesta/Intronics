package pageObjects;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.WebDriver;

public class Homepage {
	
	public WebDriver driver;
	
	public Homepage(WebDriver driver) {
		this.driver = driver;
	}
	
	//Page locators
	
	
	
	// Page Actions
	public String getHomepageTitle() {
		return driver.getTitle();
	}

}
