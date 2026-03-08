package com.insider.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

public class JobsListPage extends BasePage {

    @FindBy(css = "div[aria-label='Filter by Location: All'] div[class='filter-button filter-button-mlp']")
    private WebElement locationFilterDropdown;

    @FindBy(css = "div[aria-label='Filter by Team: Quality Assurance'] div[class='filter-button has-selected-filter filter-button-mlp']")
    private WebElement departmentFilterDropdown;

    @FindBy(css = ".postings-group")
    private List<WebElement> jobsList;

    @FindBy(css = "h5[data-qa='posting-name']")
    private List<WebElement> jobPositions;

    @FindBy(css = ".posting-category-title")
    private List<WebElement> jobDepartments;

    @FindBy(css = "span.sort-by-location")
    private List<WebElement> jobLocations;

    @FindBy(css = "body > div:nth-child(3) > div:nth-child(1) > div:nth-child(1) > div:nth-child(1) > div:nth-child(2) > div:nth-child(1) > div:nth-child(3) > div:nth-child(1) > a:nth-child(1)")
    private WebElement viewRoleButton;

    public JobsListPage(WebDriver driver) {
        super(driver);
    }

    public void filterByLocation(String location) {
        waitForVisibility(locationFilterDropdown);
        jsClick(locationFilterDropdown);
        By optionLocator = By.xpath("//a[normalize-space()='" + location + "']");
        WebElement option = wait.until(ExpectedConditions.presenceOfElementLocated(optionLocator));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", option);
        wait.until(ExpectedConditions.elementToBeClickable(option)).click();
    }

    public void filterByDepartment(String department) {
        waitForVisibility(departmentFilterDropdown);
        jsClick(departmentFilterDropdown);
        By optionLocator = By.xpath("//a[normalize-space()='" + department + "']");
        WebElement option = wait.until(ExpectedConditions.presenceOfElementLocated(optionLocator));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", option);
        wait.until(ExpectedConditions.elementToBeClickable(option)).click();
    }

    public boolean isJobsListPresent() {
        try {
            wait.until(d -> !jobsList.isEmpty());
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public List<WebElement> getJobItems() {
        wait.until(d -> !jobsList.isEmpty());
        return jobsList;
    }

    public List<String> getJobPositions() {
        return jobPositions.stream()
                .map(WebElement::getText)
                .toList();
    }

    public List<String> getJobDepartments() {
        return jobDepartments.stream()
                .map(WebElement::getText)
                .toList();
    }

    public List<String> getJobLocations() {
        return jobLocations.stream()
                .map(WebElement::getText)
                .toList();
    }

    public LeverApplicationPage clickViewRole() {
        scrollToElement(viewRoleButton);
        jsClick(viewRoleButton);

        String mainWindow = driver.getWindowHandle();
        for (String handle : driver.getWindowHandles()) {
            if (!handle.equals(mainWindow)) {
                driver.switchTo().window(handle);
                break;
            }
        }

        return new LeverApplicationPage(driver);
    }
}
