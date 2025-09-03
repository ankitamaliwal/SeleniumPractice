package SeleniumSessions;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class ElementUtil {

	private WebDriver driver;
	
	public ElementUtil(WebDriver driver) {
		this.driver = driver;
	}

	public boolean isElementDisplayed(By locator) {
		try{
			return getElement(locator).isDisplayed();
		}catch(NoSuchElementException e) {
			System.out.println("Element not displayed on the page: " + locator);
			return false;
		}
	}
	
	public WebElement getElement(By locator) {
			return driver.findElement(locator);
	}
	
	public void doSendKeys(By locator, String value) {
		getElement(locator).sendKeys(value);
	}
	
	public void doClick(By locator) {
		getElement(locator).click();
	}

	public String doElementGetText(By locator) {
		return getElement(locator).getText();
	}
	
	public int getElementsCount(By locator) {
		return driver.findElements(locator).size();
	}
	
	public List<WebElement> getElements(By locator) {
		return driver.findElements(locator);
	}
	
	public List<String> getElementsTextList(By locator) {
		List<WebElement> eleList = getElements(locator);
		List<String> eleTextList = new ArrayList<String>();
		for(WebElement e : eleList) {
			if(e.getText().length() != 0) {
				eleTextList.add(e.getText());
			}
		}
		return eleTextList;
	}

}
