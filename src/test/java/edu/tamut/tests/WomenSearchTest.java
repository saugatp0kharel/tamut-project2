package edu.tamut.tests;

import edu.tamut.base.BaseTest;
import edu.tamut.pages.HomePage;
import edu.tamut.pages.SearchResultsPage;
import edu.tamut.pages.WomenPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class WomenSearchTest extends BaseTest {

    @Test
    public void verifyWomenPageFromSearch() {
        HomePage home = new HomePage(driver);
        home.openSearchResults("Women");

        SearchResultsPage results = new SearchResultsPage(driver);
        Assert.assertTrue(results.isResultLinkDisplayed("Women for A&M-Texarkana"),
                "Women for A&M-Texarkana link not found in search results");

        results.clickFirstResultContaining("Women for A&M-Texarkana");

        WomenPage womenPage = new WomenPage(driver);
        Assert.assertTrue(womenPage.isScholarshipDonationDisplayed(), "Make a Scholarship Donation link not displayed");
        Assert.assertTrue(womenPage.isJoinWomenDisplayed(), "Join Women for A&M-Texarkana link not displayed");
        Assert.assertTrue(womenPage.titleContainsWomenForTamut(), "Title does not contain Women for A&M-Texarkana");
    }
}
