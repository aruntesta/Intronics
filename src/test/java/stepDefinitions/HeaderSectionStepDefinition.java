package stepDefinitions;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObjects.HeaderSection;
import pageObjects.PageObjectManager;
import utils.TestContextSetup;

public class HeaderSectionStepDefinition {
	
	TestContextSetup testContextSetup;
	PageObjectManager pageObjectManager;

	public HeaderSectionStepDefinition(TestContextSetup testContextSetup) {
		this.testContextSetup = testContextSetup;
	}

	@When("User clicks the sign in")
	public void user_clicks_the_sign_in() {
		HeaderSection headerSection = testContextSetup.pageObjectManager.getHeaderSection();
		headerSection.signInClick();
	}

	@Then("Login popup should appear")
	public void login_popup_should_appear() {
		HeaderSection headerSection = testContextSetup.pageObjectManager.getHeaderSection();
		assertTrue(headerSection.loginPopupVisible());

	}

	@When("User Login with the valid username {string} and password {string}")
	public void user_login_with_the_valid_username_and_password(String username, String password) {
		HeaderSection headerSection =testContextSetup.pageObjectManager.getHeaderSection();
		headerSection.enterUsername(username);
		headerSection.enterPassword(password);
		headerSection.signInSubmit();
	}

	@When("User searches the productName {string}")
	public void user_searches_the_productName(String productName) {
		HeaderSection headerSection = testContextSetup.pageObjectManager.getHeaderSection();
		headerSection.enterSearch(productName);
		headerSection.clickSearchIcon();
	}
}
