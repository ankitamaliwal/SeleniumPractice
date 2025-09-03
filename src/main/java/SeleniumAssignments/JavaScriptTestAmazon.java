package SeleniumAssignments;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class JavaScriptTestAmazon {

	static WebDriver driver;
	
	public static void main(String[] args) throws InterruptedException {

		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.amazon.in/");
		
		javaScriptUtil jsu = new javaScriptUtil(driver);
		
		System.out.println(jsu.JSgetTitle());
		
		System.out.println(jsu.JSgetURL());
		
		jsu.JSRefreshBrowser();
		
		jsu.JSNavigateBack();
		
		jsu.JSNavigateForward();
		
		jsu.JSGenerateAlert("This is my automation");
		System.out.println(driver.switchTo().alert().getText());
		driver.switchTo().alert().accept();
		
		System.out.println(jsu.JSGetPageInnerText());

		Thread.sleep(3000);
		driver.quit();
	}

//	public static String JSgetTitle() {
//		JavascriptExecutor js = (JavascriptExecutor)driver;
//		String pageTitle = js.executeScript("return document.title").toString();
//		return pageTitle;
//	}
}
