package SeleniumSessions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class TestingDriver {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver = new ChromeDriver(); //will launch chrome again
		
		WebDriver driver1 = new FirefoxDriver();
		
		driver.get("https://www.google.com"); //url will be entered on the 2nd one, 
		//because driver has broken the connection with first one and established with second one in line 11
		
		driver1.get("https://www.amazon.com");
		driver.quit();//will only close the second instance
	}

}
