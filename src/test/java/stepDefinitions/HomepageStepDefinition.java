package stepDefinitions;

import static org.testng.Assert.assertEquals;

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
import utils.TestContextSetup;

public class HomepageStepDefinition {
	TestContextSetup testContextSetup;

	public HomepageStepDefinition(TestContextSetup testContextSetup) {
		this.testContextSetup = testContextSetup;

	}

	@Given("User is on the homepage")
	public void user_is_on_the_homepage() {
		Homepage homepage = testContextSetup.pageObjectManager.getHomepage();
		System.out.println(homepage.getHomepageTitle());
	}
	

}
