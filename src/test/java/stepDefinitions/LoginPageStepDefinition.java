package stepDefinitions;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import io.cucumber.java.en.Then;
import pageObjects.LoginPage;
import utils.TestContextSetup;

public class LoginPageStepDefinition {

	TestContextSetup testContextSetup;

	public LoginPageStepDefinition(TestContextSetup testContextSetup) {
		this.testContextSetup = testContextSetup;
	}

	@Then("User should be logged in")
	public void User_should_be_logged_in() throws InterruptedException {
		LoginPage loginPage= testContextSetup.pageObjectManager.getLoginPage();
		String loginPageURL= loginPage.getLoginPageURL();
		System.out.println(loginPageURL);
	}
}
