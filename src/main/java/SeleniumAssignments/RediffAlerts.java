package SeleniumAssignments;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class RediffAlerts {

	static WebDriver driver;
		
	public static void main(String[] args) throws InterruptedException {

		driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://mail.rediff.com/cgi-bin/login.cgi");
		
		By mailId = By.cssSelector("#login1");
		By pwd = By.cssSelector("#password");
		By loginBtn = By.cssSelector(".signin-btn");
		
		PracticeElementUtil peu = new PracticeElementUtil(driver);
		
		peu.doClick(loginBtn);
		
		Thread.sleep(1000);
		
		Alert alert = driver.switchTo().alert();
		String alertText = alert.getText();
		System.out.println(alertText);
		alert.accept();
		
		Thread.sleep(1000);
		
		peu.doSingleSendKeys(mailId, "ankitamaliwal@abc.com");
		peu.doClick(loginBtn);
		
		Thread.sleep(1000);
		
		alert = driver.switchTo().alert();
		alertText = alert.getText();
		System.out.println(alertText);
		alert.accept();
		
		Thread.sleep(1000);
		
		WebElement textBox = peu.getElement(mailId);
		textBox.clear();
		peu.doSingleSendKeys(pwd, "password@123");
		peu.doClick(loginBtn);
		
		Thread.sleep(1000);
		
		driver.switchTo().alert();
		alertText = alert.getText();
		System.out.println(alertText);
		alert.accept();
	}

}
