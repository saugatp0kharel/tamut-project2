package edu.tamut.tests;

import edu.tamut.base.BaseTest;
import edu.tamut.pages.AlumniPage;
import edu.tamut.pages.HomePage;
import edu.tamut.pages.WomenPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class WomenFromAlumniTest extends BaseTest {

    @Test
    public void verifyWomenFromAlumniPage() {
        HomePage home = new HomePage(driver);
        home.open();
        home.openAlumniAndFriendsPage();

        AlumniPage alumni = new AlumniPage(driver);
        Assert.assertTrue(alumni.isOrderAlumniBrickDisplayed(), "Order Alumni Brick link not displayed");
        Assert.assertTrue(alumni.isJoinAlumniAssociationDisplayed(), "Join the Alumni Association link not displayed");
        Assert.assertTrue(alumni.isUpdateAlumniInformationDisplayed(), "Update Alumni Information link not displayed");
        Assert.assertTrue(alumni.isWomenForDisplayed(), "Women for A&M-Texarkana link not displayed");

        alumni.clickWomenForLink();

        WomenPage womenPage = new WomenPage(driver);
        Assert.assertTrue(womenPage.isScholarshipDonationDisplayed(), "Make a Scholarship Donation link not displayed");
        Assert.assertTrue(womenPage.isJoinWomenDisplayed(), "Join Women for A&M-Texarkana link not displayed");
        Assert.assertTrue(womenPage.titleContainsWomenForTamut(), "Title does not contain Women for A&M-Texarkana");
    }
}
