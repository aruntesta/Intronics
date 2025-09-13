package utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class TestBase {
	public static WebDriver driver;

	public WebDriver webDriverManager() throws IOException {

		FileInputStream fis = new FileInputStream(".\\src\\test\\resources\\global.properties");
		Properties prop = new Properties();
		prop.load(fis);
		String browserName_properties = prop.getProperty("browser");
		String browserName_Maven = System.getProperty("browser");
		// result = testCondition ? value 1 : value 2;
		String browser = browserName_Maven != null ? browserName_Maven : browserName_properties;

		String URL = prop.getProperty("URL");

		if (driver == null) {
			if (browser.equalsIgnoreCase("chrome")) {
				driver = new ChromeDriver();
				driver.manage().deleteAllCookies();
				driver.manage().window().maximize();
				driver.get(URL);
				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
			} else if (browser.equalsIgnoreCase("firefox")) {
				driver = new FirefoxDriver();
				driver.manage().deleteAllCookies();
				driver.manage().window().maximize();
				driver.get(URL);
				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
			} else if (browser.equalsIgnoreCase("edge")) {
				driver = new EdgeDriver();
				driver.manage().deleteAllCookies();
				driver.manage().window().maximize();
				driver.get(URL);
				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
			}
		}
		return driver;
	}

}
