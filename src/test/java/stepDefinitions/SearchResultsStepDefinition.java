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
import pageObjects.PageObjectManager;
import pageObjects.SearchResultsPage;
import utils.TestContextSetup;

public class SearchResultsStepDefinition {

	TestContextSetup testContextSetup;
	PageObjectManager pageObjectManager;
	String searchResultProduct;
	
	public SearchResultsStepDefinition(TestContextSetup testContextSetup) {
		this.testContextSetup = testContextSetup;
	}
	

	@Then("Search results should list the product")
	public void search_results_should_list_the_product() throws InterruptedException {
		SearchResultsPage searchResultsPage = testContextSetup.pageObjectManager.getSearchResultsPage();
		searchResultProduct = searchResultsPage.getSearchResultProduct();
		
	}

	@And("The result should match with the given productName {string}")
	public void The_result_should_match_with_the_given_productName(String productName) {
		assertEquals(productName, searchResultProduct);
		assertTrue(false);

	}

}
