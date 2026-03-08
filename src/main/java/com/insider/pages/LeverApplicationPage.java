package com.insider.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class LeverApplicationPage extends BasePage {

    @FindBy(css = "a.postings-btn, a[href*='apply'], .application-form")
    private WebElement applyButton;

    @FindBy(css = ".posting-headline h2, .posting-header .posting-headline")
    private WebElement jobTitle;

    public LeverApplicationPage(WebDriver driver) {
        super(driver);
    }

    public boolean isLeverPage() {
        try {
            wait.until(ExpectedConditions.urlContains("lever.co"));
            return driver.getCurrentUrl().contains("lever.co");
        } catch (Exception e) {
            return driver.getCurrentUrl().contains("lever.co");
        }
    }

    public boolean isApplyButtonDisplayed() {
        return isDisplayed(applyButton);
    }

    public String getJobTitle() {
        return getText(jobTitle);
    }
}
