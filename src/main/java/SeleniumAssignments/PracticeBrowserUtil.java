package SeleniumAssignments;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class PracticeBrowserUtil {

	WebDriver driver;
	
	public WebDriver InitializeDriver(String browserName) {
		switch (browserName.toLowerCase().trim()) {
		case "chrome":
			driver = new ChromeDriver();
			break;

		case "firefox":
			driver = new FirefoxDriver();
			break;
			
		case "edge":
			driver = new EdgeDriver();
			break;
			
		case "safari":
			throw new PracticeBrowserException("==SAFARI IS NOT SUPPORTED ON WINDOWS BROWSER==");
			
		default:
			System.out.println("--please pass the right browser--");
			throw new PracticeBrowserException("==INVALID BROWSER==");
		}
		return driver;
	}
	
	public void launchUrl(String appUrl) {
		
		driver.manage().window().maximize();
		
		if(appUrl == null) {
			throw new PracticeBrowserException("==APP URL CANNOT BE NULL==");
		}
		else if(appUrl.indexOf("http")!=0) {
			throw new PracticeBrowserException("==INVALID APP URL, HTTP(S) NOT PRESENT==");
		}
		else {
			driver.get(appUrl);	
		}
	
	}
	
	public void waitForPageLoadInSeconds(int n) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(n));
	}
	
	public String getPageTitle() {
		return driver.getTitle();
	}
	
	public String getPageUrl() {
		return driver.getCurrentUrl();
	}

	public void closeBrowser() {//only close current window, but session id is still retained
		driver.close();		
	}
	
	public void quitBrowser() {//makes the session id null and close all browser windows
		driver.quit();
	}
}
