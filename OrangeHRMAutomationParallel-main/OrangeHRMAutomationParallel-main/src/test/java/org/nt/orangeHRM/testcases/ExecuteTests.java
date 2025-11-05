package org.nt.orangeHRM.testcases;

import io.qameta.allure.Allure;
import io.qameta.allure.Description;
import org.nt.orangeHRM.pages.DashboardPage;
import org.nt.orangeHRM.pages.LoginPage;
import org.nt.orangeHRM.utilities.Constants;
import org.nt.orangeHRM.utilities.DriverFactory;
import org.nt.orangeHRM.utilities.TestUtility;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.FileNotFoundException;
import java.util.Arrays;
import java.util.List;

public class ExecuteTests extends DriverFactory{
	LoginPage loginPage;
	DashboardPage dashboardPage;

	@Test
	@Description("To Verify Orange HRM Logo on the the login page")
	public void verifyOrangeHRMLogoOnLoginPage() throws FileNotFoundException {
		getDriver().get(Constants.appURL);
		loginPage = new LoginPage();
		loginPage.waitForLoginPageToLoad();
		Allure.attachment("OrangeHRMLogo", TestUtility.captureScreenshot(getDriver()));
		Assert.assertTrue(loginPage.verifyOrangeHRMLogo(), "Orange HRM Logo is not displayed");
	}
	
	@Test
	@Description("To verify navigation links displayed on the home page")
	public void verifyNavigationLinksDisplayedOnDashboard() throws FileNotFoundException {
		getDriver().get(Constants.appURL);
		loginPage = new LoginPage();
		loginPage.loginWithValidCredentials();
		dashboardPage = new DashboardPage();
		dashboardPage.waitForDashboardPageToLoad();
		String[] expNavigationLinksArr = {"Admin", "PIM", "Leave", "Time", "Recruitment", "My Info", "Performance", "Dashboard", "Directory", "Maintenance", "Claim", "Buzz"};
		List<String> expNavigationLinkTexts = Arrays.asList(expNavigationLinksArr);
		Allure.attachment("NavigationLinks",TestUtility.captureScreenshot(getDriver()));
		Assert.assertTrue(dashboardPage.verifyNavigationLinks(expNavigationLinkTexts));
		dashboardPage.verifyLogOutLink();
		dashboardPage.clickOnLogOut();
	}
	
	@Test
	@Description("To verify the functionality of expand and collapse chevron")
	public void verifyFunctionalityOfExpandAndCollapseBtn() throws FileNotFoundException {
		getDriver().get(Constants.appURL);
		loginPage = new LoginPage();
		loginPage.loginWithValidCredentials();
		dashboardPage = new DashboardPage();
		dashboardPage.waitForDashboardPageToLoad();
		Allure.attachment("Expand",TestUtility.captureScreenshot(getDriver()));
		Assert.assertTrue(dashboardPage.fetchClassAttributeOfChevron().contains("left"));
		dashboardPage.clickOnExpandAndCollapseBtn();
		Allure.attachment("Collapse",TestUtility.captureScreenshot(getDriver()));
		Assert.assertTrue(dashboardPage.fetchClassAttributeOfChevron().contains("right"));
		dashboardPage.verifyLogOutLink();
		dashboardPage.clickOnLogOut();
	}

}
