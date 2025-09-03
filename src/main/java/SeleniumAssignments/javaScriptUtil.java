package SeleniumAssignments;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;

public class javaScriptUtil {

	private WebDriver driver;
	private JavascriptExecutor js; 
	
	public javaScriptUtil(WebDriver driver) {
		this.driver = driver;
		this.js = (JavascriptExecutor)driver;
	}
	
	public String JSgetTitle() {
		String pageTitle = js.executeScript("return document.title").toString();
		return pageTitle;
	}
	
	public String JSgetURL() {
		String pageTitle = js.executeScript("return document.URL").toString();
		return pageTitle;
	}

	public void JSRefreshBrowser() {
		js.executeScript("history.go(0)");
		System.out.println("Browser Refreshed");
	}
	
	public void JSNavigateBack() {
		js.executeScript("history.go(-1)");
		System.out.println("Navigated Back");
	}
	
	public void JSNavigateForward() {
		js.executeScript("history.go(1)");
		System.out.println("Navigated Forward");
	}
	
	public void JSGenerateAlert(String msg) {
		js.executeScript("alert(' " +msg+ " ')");
	}
	
	public String JSGetPageInnerText() {
		 return js.executeScript("return document.documentElement.innerText;").toString();
		
	}
	
	
}
