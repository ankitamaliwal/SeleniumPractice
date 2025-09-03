package SeleniumAssignments;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class HandlingMultipleWindows {

	static WebDriver driver;
	static Actions act;

	public static void main(String[] args) throws InterruptedException {

		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://orangehrm.com/");
		String parentWindowId = driver.getWindowHandle();
		System.out.println("ParentWindowId: " + parentWindowId + "; Title: " + driver.getTitle() + "; URL: " + driver.getCurrentUrl());
		
		By privacyPolicy = By.linkText("Privacy Policy");
		By ourOffices = By.linkText("Our Offices");
		By fb = By.cssSelector("img[alt='facebook logo']");
		By careers = By.linkText("Careers");

		Set<String> handles;

		act = new Actions(driver);
		scrollToElementAndClick(getElement(privacyPolicy));
		Thread.sleep(1000);
		handles = driver.getWindowHandles();
		getChildWindow(handles, parentWindowId);
		driver.switchTo().window(parentWindowId);
		
		moveToElementAndClick(getElement(ourOffices));
		Thread.sleep(1000);
		handles = driver.getWindowHandles();
		getChildWindow(handles, parentWindowId);
		driver.switchTo().window(parentWindowId);
		
		moveToElementAndClick(getElement(fb));
		Thread.sleep(1000);
		handles = driver.getWindowHandles();
		getChildWindow(handles, parentWindowId);
		driver.switchTo().window(parentWindowId);
	}

	public static void getChildWindow(Set<String> handle, String parentWindowId) throws InterruptedException {
		Iterator<String> it = handle.iterator();

		while (it.hasNext()) {
			String windowId = it.next();
			driver.switchTo().window(windowId);
			if (!(windowId.equals(parentWindowId))) {
				System.out.println("Window ID: " + windowId + "; Title: " + driver.getTitle() + "; URL: "
						+ driver.getCurrentUrl());
				Thread.sleep(2000);
				driver.close();
			}
		}
	}

	public static void scrollToElementAndClick(WebElement element) {
		act.scrollToElement(element).perform();
		doActionsClick(element);
	}

	public static void moveToElementAndClick(WebElement element) {
		moveToElement(element);
		doActionsClick(element);
	}

	public static void doActionsClick(WebElement element) {
		act.click(element).perform();
	}

	public static void moveToElement(WebElement element) {
		act.moveToElement(element).build().perform();
	}

	public static WebElement getElement(By locator) {
		return driver.findElement(locator);
	}
}
