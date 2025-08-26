package utils;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class GenericUtils {

	public WebDriver driver;
	public WebDriverWait explicityWait;


	public GenericUtils(WebDriver driver) {
		this.driver = driver;
		this.explicityWait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}

	public WebElement waitForVisibilityOfElementLocated(By locator) {
		return explicityWait.until(ExpectedConditions.visibilityOfElementLocated(locator));
	}
	
	
}
