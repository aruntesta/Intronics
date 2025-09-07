package stepDefinitions;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObjects.Homepage;
import pageObjects.PageObjectManager;
import utils.TestContextSetup;

public class HomepageStepDefinition {
	TestContextSetup testContextSetup;
	PageObjectManager pageObjectManager;
	Homepage homepage;

	public HomepageStepDefinition(TestContextSetup testContextSetup) {
		this.testContextSetup = testContextSetup;
		homepage = testContextSetup.pageObjectManager.getHomepage();

	}

	@Given("User is on the homepage")
	public void user_is_on_the_homepage() {
		System.out.println(homepage.getHomepageTitle());
	}

	@Then("the home page should display the banner")
	public void the_home_page_should_display_the_banner() {
		boolean bannerPresent = homepage.getBanner();
		assertTrue(bannerPresent);
	}

	@Then("the navigation menu should be visible")
	public void the_navigation_menu_should_be_visible() {
		boolean navigationMenu = homepage.getMainNavigationLink();
		assertTrue(navigationMenu);
	}

	@Then("the logo should be visible")
	public void the_logo_should_be_visible() {
		boolean logoValidation = homepage.getLogo();
		assertTrue(logoValidation);

	}

	@Then("featured products should be displayed")
	public void featured_products_should_be_displayed() {
		boolean featuredProductsValidation = homepage.getFeatureProducts();
		assertTrue(featuredProductsValidation);

	}
}
