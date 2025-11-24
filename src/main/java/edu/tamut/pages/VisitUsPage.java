package edu.tamut.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class VisitUsPage {

    private WebDriver driver;

    private By upcomingEventsLink = By.linkText("Upcoming Events");
    private By scheduleCampusTourLink = By.linkText("Schedule a Campus Tour");
    private By virtualTourLink = By.linkText("Virtual Tour");

    public VisitUsPage(WebDriver driver) {
        this.driver = driver;
    }

    public boolean isUpcomingEventsDisplayed() {
        return driver.findElement(upcomingEventsLink).isDisplayed();
    }

    public boolean isScheduleCampusTourDisplayed() {
        return driver.findElement(scheduleCampusTourLink).isDisplayed();
    }

    public boolean isVirtualTourDisplayed() {
        return driver.findElement(virtualTourLink).isDisplayed();
    }

    public boolean titleContainsVisitUs() {
        return driver.getTitle().contains("Visit Us");
    }
}
