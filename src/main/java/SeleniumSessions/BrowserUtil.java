package SeleniumSessions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class BrowserUtil {
	//Utility - reusable
	WebDriver driver;
	
	public WebDriver initDriver(String BrowserName) {
		System.out.println("Browser name: " + BrowserName);
		
		switch (BrowserName.trim().toLowerCase()) {
		case "chrome":
			driver = new ChromeDriver();
			break;
		case "edge":
			driver = new EdgeDriver();
			break;
		case "firefox":
			driver = new FirefoxDriver();
			break;
		default:
			System.out.println("Please pass the right browser name: " + BrowserName);
			throw new BrowserException("==INVALID BROWSER==");
		}
		return driver;
	}
	
	public void launchUrl(String url) {
		System.out.println("Application url: " + url);
		if(url == null) {
			throw new BrowserException("==INVALID APP URL; url cannot be null==");
		}
		if(url.indexOf("http")!=0) {
			throw new BrowserException("==INVALID APP URL; http(s) is missing/miss placed==");
		}
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.get(url);
	}
	
	public String getPageTitle() {
		return driver.getTitle();
	}

	public String getPageUrl() {
		return driver.getCurrentUrl();
	}

	public void closeBrowser() {
		driver.close();
	}
	
	public void quitBrowser() {
		driver.quit();
	}
	
	
}
