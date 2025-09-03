package SeleniumSessions;

public class LoginPageTest {

	public static void main(String[] args) {

		BrowserUtil brUtil = new BrowserUtil();
		brUtil.initDriver("Chrome");
		brUtil.launchUrl("https://www.facebook.com/");
		//brUtil.launchUrl("http://naveenautomationlabs.com/opencart/index.php?route=account/login");
		String title = brUtil.getPageTitle();
		VerificationUtil.verifyEquals(title, "Account Login");
		String appUrl = brUtil.getPageUrl();
		VerificationUtil.verifyContains(appUrl, "route=account/login");
		brUtil.quitBrowser();
	}

}
