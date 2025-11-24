package edu.tamut.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import edu.tamut.base.BaseTest;
import edu.tamut.pages.AcademicProgramsPage;
import edu.tamut.pages.ComputerSciencePage;

public class ComputerScienceFromMainTest extends BaseTest {

    @Test
    public void verifyComputerScienceFromMainAndVisitUs() {
        // 1. Go directly to the Academic Programs page
        driver.get("https://www.tamut.edu/academic-programs/index.html");

        // 2. On Academic Programs page, click Computer Science -> Learn More
        AcademicProgramsPage programsPage = new AcademicProgramsPage(driver);
        programsPage.clickComputerScienceLearnMore();

        // 3. On the Computer Science program page, click "Visit Us"
        ComputerSciencePage computerSciencePage = new ComputerSciencePage(driver);
        computerSciencePage.clickVisitUs();

        // 4. Verify that we landed on some Visit page
        String title = driver.getTitle();
        Assert.assertTrue(
                title != null && title.toLowerCase().contains("visit"),
                "Expected page title to contain 'Visit' but was: " + title
        );
    }
}
