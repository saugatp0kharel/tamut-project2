package edu.tamut.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AlumniPage {

    private WebDriver driver;

    private By orderAlumniBrickLink = By.linkText("Order Alumni Brick");
    private By joinAlumniAssociationLink = By.linkText("Join the Alumni Association");
    private By updateAlumniInformationLink = By.linkText("Update Alumni Information");
    private By womenForLink = By.linkText("Women for A&M-Texarkana");

    public AlumniPage(WebDriver driver) {
        this.driver = driver;
    }

    public boolean isOrderAlumniBrickDisplayed() {
        return driver.findElement(orderAlumniBrickLink).isDisplayed();
    }

    public boolean isJoinAlumniAssociationDisplayed() {
        return driver.findElement(joinAlumniAssociationLink).isDisplayed();
    }

    public boolean isUpdateAlumniInformationDisplayed() {
        return driver.findElement(updateAlumniInformationLink).isDisplayed();
    }

    public boolean isWomenForDisplayed() {
        return driver.findElement(womenForLink).isDisplayed();
    }

    public void clickWomenForLink() {
        driver.findElement(womenForLink).click();
    }
}
