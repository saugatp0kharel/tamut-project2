package edu.tamut.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;

public class HomePage {

    private WebDriver driver;
    private String url = "https://tamut.edu";

    private By aboutMenu = By.linkText("About");
    private By visitUsLink = By.linkText("Visit Us");

    private By academicsMenu = By.linkText("Academics");
    private By academicProgramsLink = By.linkText("Academic Programs");

    private By alumniAndFriendsMenu = By.linkText("Alumni & Friends");

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    public void open() {
        driver.get(url);
    }

    public void clickVisitUsFromAbout() {
        Actions actions = new Actions(driver);
        actions.moveToElement(driver.findElement(aboutMenu)).perform();
        driver.findElement(visitUsLink).click();
    }

    public void openAcademicProgramsPage() {
        Actions actions = new Actions(driver);
        actions.moveToElement(driver.findElement(academicsMenu)).perform();
        driver.findElement(academicProgramsLink).click();
    }

    public void openAlumniAndFriendsPage() {
        driver.findElement(alumniAndFriendsMenu).click();
    }

    public void openSearchResults(String query) {
        String encoded = query.trim().replace(" ", "+");
        String searchUrl = "https://tamut.edu/search/index.html?q=" + encoded;
        driver.get(searchUrl);
    }
}
