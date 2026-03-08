package com.insider.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class CareersPage extends BasePage {

    private static final String QA_CAREERS_URL = "https://useinsider.com/careers/quality-assurance/";

    @FindBy(css = ".inso-btn.see-more")
    private WebElement teamsBlock;

    @FindBy(css = ".location-slider, [data-id='locations'], #career-our-location")
    private WebElement locationsBlock;

    @FindBy(css = ".life-at-insider, [data-id='life-at-insider'], #life-at-insider")
    private WebElement lifeAtInsiderBlock;

    @FindBy(xpath = "//a[normalize-space()='6 Open Positions']")
    private WebElement seeAllQaJobsButton;

    public CareersPage(WebDriver driver) {
        super(driver);
    }

    public CareersPage openQACareers() {
        driver.get(QA_CAREERS_URL);
        return this;
    }

    public boolean isTeamsBlockDisplayed() {
        return isDisplayed(teamsBlock);
    }

    public void clickTeamsBlockIfDisplayed() {
        if (isDisplayed(teamsBlock)) {
            jsClick(teamsBlock);
        }
    }

    public boolean isLocationsBlockDisplayed() {
        return isDisplayed(locationsBlock);
    }

    public boolean isLifeAtInsiderBlockDisplayed() {
        return isDisplayed(lifeAtInsiderBlock);
    }

    public JobsListPage clickSeeAllQAJobs() {
        scrollToElement(seeAllQaJobsButton);
        jsClick(seeAllQaJobsButton);
        return new JobsListPage(driver);
    }
}
