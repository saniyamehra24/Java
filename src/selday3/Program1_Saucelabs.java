package selday3;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.reporters.jq.Main;

public class Program1_Saucelabs {
	public static void main(String[] args) throws MalformedURLException {
		String SAUCE_USERNAME = "oauth-saniyam379-faf96";
	    String SAUCE_ACCESS_KEY = "37a909e0-6df6-40b2-9040-22b57674ff76";

	    // Sauce Labs URL

	    URL url = new URL("https://ondemand.eu-central-1.saucelabs.com:443/wd/hub");
	    // Desired Capabilities
	    ChromeOptions browserOptions = new ChromeOptions();
	    browserOptions.setPlatformName("Windows 11");
	    browserOptions.setBrowserVersion("latest");
	    Map<String, Object> sauceOptions = new HashMap<>();
	    sauceOptions.put("username", SAUCE_USERNAME);
	    sauceOptions.put("accessKey", SAUCE_ACCESS_KEY);
	    sauceOptions.put("build", "selenium-build-AK0NR");
	    sauceOptions.put("name", "coforge_nov_25");
	    browserOptions.setCapability("sauce:options", sauceOptions);
	   

	    // Create Remote WebDriver session
	    RemoteWebDriver driver = new RemoteWebDriver(url, browserOptions);

	  
	        // Test Steps
	        driver.get("https://www.google.com");
	        System.out.println("Title of the page is: " + driver.getTitle());

	}
	}
