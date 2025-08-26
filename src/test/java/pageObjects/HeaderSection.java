package pageObjects;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import utils.GenericUtils;

public class HeaderSection {

	private WebDriver driver;
	private GenericUtils explicityWait;

	public HeaderSection(WebDriver driver) {
		this.driver = driver;
		this.explicityWait = new GenericUtils(driver);
	}

	// Page locators
	private By signInLink = By.xpath("//span[@class='d-none d-lg-inline']");
	private By loginPopup = By.xpath("//div[@class='login-modal']");
	private By userNameTextBox = By.xpath("//input[@type='email']");
	private By passwordTextBox = By.xpath("//input[@type='password']");
	private By signInBtn = By.cssSelector("button[value='Login']");
	private By searchBox = By.xpath("//input[@id='header-search-input']");
	private By searchIcon = By.xpath("//button[@name='search']");

	// Locators actions
	public void signInClick() {
		driver.findElement(signInLink).click();
	}

	public boolean loginPopupVisible() {
		return explicityWait.waitForVisibilityOfElementLocated(loginPopup).isDisplayed();
	}

	public void enterUsername(String usrname) {
		driver.findElement(userNameTextBox).sendKeys(usrname);
	}
	
	public void enterPassword(String pswrd) {
		driver.findElement(passwordTextBox).sendKeys(pswrd);
	}
	
	public void signInSubmit() {
		driver.findElement(signInBtn).click();
	}
	
	public void enterSearch(String prdtNme) {
		explicityWait.waitForVisibilityOfElementLocated(searchBox).sendKeys(prdtNme);
	}
	
	public void clickSearchIcon() {
		explicityWait.waitForVisibilityOfElementLocated(searchIcon).click();
	}
}
