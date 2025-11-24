package edu.tamut.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ComputerSciencePage {

    private WebDriver driver;
    private WebDriverWait wait;

    // Links expected on the Computer Science page (from assignment)
    private By accreditationLink = By.partialLinkText("Accreditation");
    private By facultyLink = By.partialLinkText("Faculty");
    private By applyHereLink = By.partialLinkText("Apply Here");
    private By visitUsLink = By.xpath("//a[contains(.,'Visit Us')]");

    public ComputerSciencePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public boolean isAccreditationDisplayed() {
        WebElement el = wait.until(
                ExpectedConditions.visibilityOfElementLocated(accreditationLink)
        );
        return el.isDisplayed();
    }

    public boolean isFacultyDisplayed() {
        WebElement el = wait.until(
                ExpectedConditions.visibilityOfElementLocated(facultyLink)
        );
        return el.isDisplayed();
    }

    public boolean isApplyHereDisplayed() {
        WebElement el = wait.until(
                ExpectedConditions.visibilityOfElementLocated(applyHereLink)
        );
        return el.isDisplayed();
    }

    public boolean isVisitUsDisplayed() {
        WebElement el = wait.until(
                ExpectedConditions.visibilityOfElementLocated(visitUsLink)
        );
        return el.isDisplayed();
    }

    public void clickVisitUs() {
        WebElement link = wait.until(
                ExpectedConditions.elementToBeClickable(visitUsLink)
        );
        link.click();
    }
}
