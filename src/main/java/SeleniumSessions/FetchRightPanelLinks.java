package SeleniumSessions;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FetchRightPanelLinks {
	static WebDriver driver;
	public static void main(String[] args) throws URISyntaxException, MalformedURLException, IOException {

		driver = new ChromeDriver();
		driver.get("http://naveenautomationlabs.com/opencart/index.php?route=account/login");
		
		By rightPanelLinks = By.className("list-group-item");
		List<WebElement> rightPanelLinksList = driver.findElements(rightPanelLinks);
		System.out.println(rightPanelLinksList.size());
		
		String url;
		int responseCode;
		
		for(WebElement e: rightPanelLinksList) {
			url = e.getDomAttribute("href");
			HttpURLConnection urlConn = (HttpURLConnection)(new URI(url)).toURL().openConnection();
			urlConn.connect();
			responseCode = urlConn.getResponseCode();
			if(responseCode >= 400) {
				System.out.println(url + " : is a BROKEN link with response code : " + responseCode);
			}
			else {
				System.out.println(url + " : is a VALID link with response code : " + responseCode);
			}
		}
		
		

//		ElementUtil elUtil = new ElementUtil(driver);
//		int actLinksCount = elUtil.getElementsCount(rightPanelLinks);
//		System.out.println(actLinksCount);
		
	}

}
