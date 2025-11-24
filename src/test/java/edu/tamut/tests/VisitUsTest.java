package edu.tamut.tests;

import edu.tamut.base.BaseTest;
import edu.tamut.pages.HomePage;
import edu.tamut.pages.VisitUsPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class VisitUsTest extends BaseTest {

    @Test
    public void testVisitUsFromMainPage() {
        HomePage home = new HomePage(driver);
        home.open();
        home.clickVisitUsFromAbout();

        VisitUsPage visitUs = new VisitUsPage(driver);

        Assert.assertTrue(visitUs.isUpcomingEventsDisplayed(), "Upcoming Events link is not displayed");
        Assert.assertTrue(visitUs.isScheduleCampusTourDisplayed(), "Schedule a Campus Tour link is not displayed");
        Assert.assertTrue(visitUs.isVirtualTourDisplayed(), "Virtual Tour link is not displayed");
        Assert.assertTrue(visitUs.titleContainsVisitUs(), "Page title does not contain Visit Us");
    }
}
