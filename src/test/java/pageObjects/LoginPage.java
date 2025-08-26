package pageObjects;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.WebDriver;

public class LoginPage {
	private WebDriver driver;

	// Page locators
	
	public LoginPage(WebDriver driver) {
		this.driver = driver;
		
	}
	
	//Page actions
	public String getLoginPageURL() throws InterruptedException {
		Thread.sleep(2000);
		 return driver.getCurrentUrl();
	}

}
