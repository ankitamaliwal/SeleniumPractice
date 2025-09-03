package SeleniumSessions;

import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chromium.ChromiumDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

public class TopCastingOptions {

	public static void main(String[] args) {
		
		//1. CD d = new CD();
		//valid but not recommended; limited to browser only
		//cannot be used for cross browser testing
//		ChromeDriver driver = new ChromeDriver();
//		FirefoxDriver driver1 = new FirefoxDriver();
//		EdgeDriver driver2 = new EdgeDriver();
		
		//2. WD d = new CD();  
		//valid and recommended
		//used for cross browser testing
//		WebDriver driverW = new ChromeDriver();
//		driverW = new FirefoxDriver();
//		driverW = new EdgeDriver();
		
		//3. WD d = new RWD();
		//valid and recommended
		//used for running tests on Selenium grid, remote server, AWS Cloud, VMs, jenkins, CICD
		//WebDriver diverW1 = new RemoteWebDriver(remoteAddress, capabilities); 
		
		//4. SearchContext d = new CD();
		//valid not recommended
		//SearchContext driver = new ChromeDriver();
		
		//5. RWD d = new CD();
		//valid & recommended - used for cross browser testing
		//used for running tests on local machine
//		RemoteWebDriver driver = new ChromeDriver();
//		driver = new FirefoxDriver();
//		driver = new EdgeDriver();
		
		//6. ChD d = new CD();
		//valid but not recommended
		//used only for chrome and edge
		//ChromiumDriver driver = new ChromeDriver();
		//driver = new EdgeDriver();
		
		//7. SC d = new RWD();
		//valid but not recommended
		//only 2 methods can be accessed which are present in Search Context
		//SearchContext driver = new RemoteWebDriver(remoteAddress, capabilities);
		
	}

}
