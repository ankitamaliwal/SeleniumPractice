package SeleniumSessions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;

public class CrossBrowserTest {

	static WebDriver driver;
	
	public static void main(String[] args) {
		
		String browser = "safari";
		System.out.println("Browser = "+ browser);
		switch (browser.toLowerCase().trim()) {
		case "chrome":
			driver = new ChromeDriver();
			break;
		
		case "firefox":
			driver = new FirefoxDriver();
			break;
			
		case "edge":
			driver = new EdgeDriver();
			break;
			
//Safari tests cannot be executed on Windows machines - Apple has stopped supporting windows
//		case "safari":
//			driver = new SafariDriver();
//			break;
			
		default:
			System.out.println("plz pass correct browser name: " + browser);
			throw new BrowserException("==INVALID BROWSER==");
		}

		driver.get("https://www.zoom.com/");
		String title = driver.getTitle();
		System.out.println("Page title: " + title);
		
		if(title.equals("One platform to connect | Zoom")) {
			System.out.println("Test passed");
		}
		else {
			System.out.println("Test failed");
		}
		
		String pageUrl = driver.getCurrentUrl();
		System.out.println("Page Url: " + pageUrl);
		
		if(pageUrl.contains("zoom.com/")) {
			System.out.println("Url is correct");
		}
		else {
			System.out.println("Url is incorrect");
		}
		driver.quit();
	}

}
