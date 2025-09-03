package SeleniumSessions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebDriverBasics {

	public static void main(String[] args) {
		
		//1. open browser: chrome
		WebDriver driver = new ChromeDriver();
		
		//2. enter the url
		driver.get("https://www.google.com");
		
		//3. get the page title
		String title = driver.getTitle();
		System.out.println("page title: " + title);
		
		//Automation Steps + Validation(Assertions) --> Automation Testing
		
		//4. validation checkpoint: actual v/s expected
		if(title.equals("Google")) {
			System.out.println("Title is correct: Test Passed");
		}
		else {
			System.out.println("Title is incorrect: Test Failed");
		}
		
		//5. close the browser
		driver.quit();
		
	}

}
