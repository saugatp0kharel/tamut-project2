package edu.tamut.tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import edu.tamut.base.BaseTest;
import edu.tamut.pages.SearchResultsPage;

public class ComputerScienceSearchTest extends BaseTest {

    @Test
    public void verifyComputerScienceFromSearch() {
        // 1. Go directly to the search results page for "Computer Science"
        driver.get("https://www.tamut.edu/search/index.html?q=Computer+Science");

        // 2. Use the SearchResultsPage to click on the first result that contains "Computer Science"
        SearchResultsPage resultsPage = new SearchResultsPage(driver);
        resultsPage.clickFirstResultContaining("Computer Science");

        // 3. Now we should be on the Computer Science program page.
        //    We verify that the important links exist on the page.

        // Accreditation
        boolean hasAccreditation =
                driver.findElements(By.partialLinkText("Accreditation")).size() > 0;
        Assert.assertTrue(
                hasAccreditation,
                "Accreditation link is not found on Computer Science page"
        );

        // Faculty
        boolean hasFaculty =
                driver.findElements(By.partialLinkText("Faculty")).size() > 0;
        Assert.assertTrue(
                hasFaculty,
                "Faculty link is not found on Computer Science page"
        );

        // Apply Here
        boolean hasApplyHere =
                driver.findElements(By.partialLinkText("Apply Here")).size() > 0;
        Assert.assertTrue(
                hasApplyHere,
                "Apply Here link is not found on Computer Science page"
        );

        // Visit / Visit Us
        boolean hasVisit =
                driver.findElements(By.xpath("//a[contains(.,'Visit')]")).size() > 0;
        Assert.assertTrue(
                hasVisit,
                "Visit / Visit Us link is not found on Computer Science page"
        );
    }
}
