package org.nt.orangeHRM.testcases;

import org.nt.orangeHRM.utilities.Constants;
import org.nt.orangeHRM.utilities.DriverFactory;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TestRunner extends DriverFactory {
    GoogleSearchPage googleSearchPage;
    SearchResultsPage searchResultsPage;


    @Test
    public void searchSeleniumTest(){
        getDriver().get(Constants.appURL);
        googleSearchPage = new GoogleSearchPage( );
        googleSearchPage.enterSearchCriteria("Selenium");
        searchResultsPage = new SearchResultsPage();
        Assert.assertTrue(searchResultsPage.validateSearchResults("https://www.selenium.dev"));
    }

    @Test
    public void searchApachePOITest(){
        getDriver().get(Constants.appURL);
        googleSearchPage = new GoogleSearchPage();
        googleSearchPage.enterSearchCriteria("Apache POI");
        searchResultsPage = new SearchResultsPage();
        Assert.assertTrue(searchResultsPage.validateSearchResults("https://poi.apache.org"));
    }

    @Test
    public void searchJenkinsTest(){
        getDriver().get(Constants.appURL);
        googleSearchPage = new GoogleSearchPage();
        googleSearchPage.enterSearchCriteria("Jenkins");
        searchResultsPage = new SearchResultsPage();
        Assert.assertTrue(searchResultsPage.validateSearchResults("https://www.jenkins.io"));
    }


}
