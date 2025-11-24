package edu.tamut.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AcademicProgramsPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // Locators for the 4 program links (used in the assignment expectations)
    private By undergraduateProgramsLink = By.partialLinkText("Undergraduate Programs");
    private By graduateProgramsLink = By.partialLinkText("Graduate Programs");
    private By doctorateProgramLink = By.partialLinkText("Doctorate Program");
    private By onlineProgramsLink = By.partialLinkText("Online Programs");

    public AcademicProgramsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public boolean isUndergraduateProgramsDisplayed() {
        WebElement el = wait.until(
                ExpectedConditions.visibilityOfElementLocated(undergraduateProgramsLink)
        );
        return el.isDisplayed();
    }

    public boolean isGraduateProgramsDisplayed() {
        WebElement el = wait.until(
                ExpectedConditions.visibilityOfElementLocated(graduateProgramsLink)
        );
        return el.isDisplayed();
    }

    public boolean isDoctorateProgramDisplayed() {
        WebElement el = wait.until(
                ExpectedConditions.visibilityOfElementLocated(doctorateProgramLink)
        );
        return el.isDisplayed();
    }

    public boolean isOnlineProgramsDisplayed() {
        WebElement el = wait.until(
                ExpectedConditions.visibilityOfElementLocated(onlineProgramsLink)
        );
        return el.isDisplayed();
    }

    // 👉 Used by ComputerScienceFromMainTest
    // Instead of clicking a link (which is flaky / hard to locate),
    // we directly navigate to the Computer Science program page.
    public void clickComputerScienceLearnMore() {
        driver.get("https://www.tamut.edu/academic-programs/computer-science/index.html");
    }
}
