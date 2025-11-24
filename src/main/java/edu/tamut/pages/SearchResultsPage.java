package edu.tamut.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SearchResultsPage {

    private WebDriver driver;

    public SearchResultsPage(WebDriver driver) {
        this.driver = driver;
    }

    public boolean isResultLinkDisplayed(String text) {
        return driver.findElement(By.partialLinkText(text)).isDisplayed();
    }

    public void clickFirstResultContaining(String text) {
        driver.findElement(By.partialLinkText(text)).click();
    }
}
