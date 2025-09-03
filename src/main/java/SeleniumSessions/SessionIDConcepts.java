package SeleniumSessions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SessionIDConcepts {

	public static void main(String[] args) {

		// 1. open browser: chrome
		WebDriver driver = new ChromeDriver();

		// 2. enter the url
		driver.get("https://www.google.com");

		// 3. get the page title
		String title = driver.getTitle();
		System.out.println("page title: " + title);

		// 4. validation checkpoint: actual v/s expected
		String url = driver.getCurrentUrl();
		System.out.println("Page url: " + url);
		
		// 5. close the browser
//		driver.quit(); //close browser, sid becomes null
		driver.close(); //sid remains same, but cannot use it again as the browser is closed and hence it becomes an invalid session id
		
		//sid(session id) becomes null
		
//		driver  = new ChromeDriver();
//		driver.get("https://www.google.com");
		
		System.out.println(driver.getTitle()); 
		
		//quit(): NoSuchSessionException: invalid session id: session deleted as the browser has closed the connection - browser.quit()
		//close(): NoSuchSessionException: invalid session id
		

	}

}
