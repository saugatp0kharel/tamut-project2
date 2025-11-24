package edu.tamut.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class WomenPage {

    private WebDriver driver;

    private By scholarshipDonationLink = By.linkText("Make a Scholarship Donation");
    private By joinWomenLink = By.linkText("Join Women for A&M-Texarkana");

    public WomenPage(WebDriver driver) {
        this.driver = driver;
    }

    public boolean isScholarshipDonationDisplayed() {
        return driver.findElement(scholarshipDonationLink).isDisplayed();
    }

    public boolean isJoinWomenDisplayed() {
        return driver.findElement(joinWomenLink).isDisplayed();
    }

    public boolean titleContainsWomenForTamut() {
        return driver.getTitle().contains("Women for A&M-Texarkana");
    }
}
