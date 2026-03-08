package com.insider.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage {

    private static final String URL = "https://useinsider.com/";

    @FindBy(css = ".header-wrapper")
    private WebElement navBar;

    @FindBy(css = "#hero-section, .hero-section, .home-hero, [class*='hero']")
    private WebElement heroSection;

    @FindBy(xpath = "//a[contains(@class,'nav-link') and contains(text(),'Company')]")
    private WebElement companyMenu;

    @FindBy(xpath = "//a[contains(text(),'Careers')]")
    private WebElement careersLink;

    @FindBy(css = "#wt-cli-accept-all-btn")
    private WebElement cookieAcceptButton;

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public HomePage open() {
        driver.get(URL);
        return this;
    }

    public void acceptCookies() {
        try {
            if (isDisplayed(cookieAcceptButton)) {
                click(cookieAcceptButton);
            }
        } catch (Exception ignored) {
        }
    }

    public boolean isNavBarDisplayed() {
        return isDisplayed(navBar);
    }

    public boolean isHeroSectionDisplayed() {
        return isDisplayed(heroSection);
    }

    public boolean isPageLoaded() {
        return isNavBarDisplayed();
    }

    public CareersPage navigateToCareers() {
        click(companyMenu);
        click(careersLink);
        return new CareersPage(driver);
    }
}
