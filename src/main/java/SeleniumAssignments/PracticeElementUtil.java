package SeleniumAssignments;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class PracticeElementUtil {

	private WebDriver driver;
	private Actions act;

	public PracticeElementUtil(WebDriver driver) {
		this.driver = driver;
		this.act = new Actions(this.driver);
	}

	public void doRadioClick(By locator) {
		if (getElement(locator).isSelected() == false) {
			getElement(locator).click();
		}
	}

	public void doChkBtnCheck(By locator, boolean b) {
		if (b == true) {
			if (getElement(locator).isSelected() == false) {
				getElement(locator).click();
				System.out.println("checked the checkbox");
			}
		} else {
			if (getElement(locator).isSelected() == true) {
				getElement(locator).click();
				System.out.println("checked the checkbox");
			}
		}
	}

	public Select getSelectDropdown(By locator) {
		WebElement we = getElement(locator);
		return new Select(we);
	}

	public String getFirstSelectedvalue(By locator) {
		Select select = getSelectDropdown(locator);
		return select.getFirstSelectedOption().getText();
	}

	public void doSelectByValue(By locator, String str) {
		Select select = new Select(getElement(locator));
		select.selectByValue(str);
	}

	public void doSelectByVisibleText(By locator, String str) {
		Select select = new Select(getElement(locator));
		select.selectByVisibleText(str);
	}

	public void doSelectByIndex(By locator, int index) {
		Select select = new Select(getElement(locator));
		select.selectByIndex(index);
	}

	public int getDropDownOptionsCount(By locator) {
		Select select = new Select(getElement(locator));
		return select.getOptions().size();
	}

	public List<String> getDropDownValuesList(By locator) {
		Select select = new Select(getElement(locator));
		List<WebElement> optionList = select.getOptions();
		System.out.println("Total Number of Options: " + optionList.size());

		List<String> optionsValueList = new ArrayList<String>();
		for (WebElement e : optionList) {
			optionsValueList.add(e.getText());
		}
		return optionsValueList;
	}

	public void selectDropDownValueWithoutSelectClass(By locator, String value) {
		List<WebElement> select = getElements((locator));
		for (WebElement e : select) {
			if (e.getText().contains(value)) {
				e.click();
				break;
			}
		}
	}

	public String doGetText(By locator) {
		return getElement(locator).getText();
	}

	public void doClick(By locator) {
		getElement(locator).click();
	}

	public void doSingleSendKeys(By locator, String value) {
		if (value == null) { // Handling IllegalArgumentException
			throw new PracticeElementException("==null value not allowed==");
		}
		getElement(locator).sendKeys(value);
	}

	public void doMultipleSendKeys(By locator, CharSequence... value)// CharSequence... accepts any number of Strings
	{
		getElement(locator).sendKeys(value); // didn't handle null exception, because I don't want to validate each &
												// every value
	}

	public boolean isElementDisplayed(By locator) {
		try {
			return getElement(locator).isDisplayed();
		} catch (NoSuchElementException e) {
			System.out.println("Element NOT displayed on the page: " + locator);
			return false;
		}
	}

	public boolean isElementEnabled(By locator) {
		try {
			return getElement(locator).isEnabled();
		} catch (NoSuchElementException e) {
			System.out.println("Element NOT enabled on the page: " + locator);
			return false;
		}
	}

	public List<WebElement> getElements(By locator) {
		return driver.findElements(locator);
	}

	public WebElement getElement(By locator) {
		return driver.findElement(locator);
	}

	public void moveToElement(By locator) {
		act.moveToElement(getElement(locator)).perform();
	}
	
	public void moveToElement(WebElement element) {
		act.moveToElement(element).build().perform();
	}
	
	public void menuSubMenuHandlingLevel2(By menuLevel1, By menuLevel2, String actionType) throws InterruptedException {
		if (actionType.equalsIgnoreCase("click")) {
			doClick(menuLevel1);
		} else {
			moveToElement(menuLevel1);
		}
		Thread.sleep(2000);
		doClick(menuLevel2);
	}

	public void menuSubMenuHandlingLevel3(By menuLevel1, By menuLevel2, By menuLevel3) throws InterruptedException {
		doClick(menuLevel1);
		Thread.sleep(2000);
		moveToElement(menuLevel2);
		Thread.sleep(2000);
		doClick(menuLevel3);
	}

	public void menuSubMenuHandlingLevel4(By menuLevel1, By menuLevel2, By menuLevel3, By menuLevel4, String actionType)
			throws InterruptedException {
		if (actionType.equalsIgnoreCase("click")) {
			doClick(menuLevel1);
		} else {
			moveToElement(menuLevel1);
		}
		Thread.sleep(2000);
		moveToElement(menuLevel2);
		Thread.sleep(2000);
		moveToElement(menuLevel3);
		Thread.sleep(2000);
		doClick(menuLevel4);
	}
	
	public void doActionsSendKeys(By locator, String value) {
		act.sendKeys(getElement(locator), value).perform();
	}
	
	public void doActionsClick(By locator) {
		act.click(getElement(locator)).perform();
	}
	
	public void doSendKeysWithPause(By locator, String value) {
		char nameArray[] = value.toCharArray();
		for(char ch : nameArray) {
			act
				.sendKeys(driver.findElement(locator), String.valueOf(ch))
					.pause(500)
						.perform();
		}
	}
}
