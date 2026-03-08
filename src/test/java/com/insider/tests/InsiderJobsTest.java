package com.insider.tests;

import com.insider.pages.*;
import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.util.List;

@Epic("Insider Careers")
@Feature("QA Job Listings")
public class InsiderJobsTest extends BaseTest {

    @Test(priority = 1, description = "Open Insider home page and verify main blocks are loaded")
    @Description("Navigate to Insider home page and verify that all main blocks are loaded successfully")
    @Severity(SeverityLevel.BLOCKER)
    public void testHomePageIsLoaded() {
        HomePage homePage = new HomePage(driver);
        homePage.open();
        homePage.acceptCookies();

        Assert.assertTrue(homePage.isPageLoaded(),
                "Home page main blocks should be loaded");
    }

    @Test(priority = 2, description = "Navigate to QA careers, filter jobs and verify list is present")
    @Description("Open QA Careers page, apply location and department filters, verify job list is present")
    @Severity(SeverityLevel.CRITICAL)
    public void testQAJobsFilterAndList() {
        HomePage homePage = new HomePage(driver);
        homePage.open();
        homePage.acceptCookies();

        CareersPage careersPage = new CareersPage(driver);
        careersPage.openQACareers();

        careersPage.clickTeamsBlockIfDisplayed();

        JobsListPage jobsListPage = careersPage.clickSeeAllQAJobs();
        jobsListPage.filterByLocation("Istanbul, Turkiye");
        jobsListPage.filterByDepartment("Quality Assurance");

        Assert.assertTrue(jobsListPage.isJobsListPresent(),
                "Job list should be present after filtering");
    }

    @Test(priority = 3, description = "Verify all jobs contain correct Position, Department and Location")
    @Description("Verify that all listed jobs have correct Position, Department and Location values")
    @Severity(SeverityLevel.CRITICAL)
    public void testJobDetailsAreCorrect() {
        HomePage homePage = new HomePage(driver);
        homePage.open();
        homePage.acceptCookies();

        CareersPage careersPage = new CareersPage(driver);
        careersPage.openQACareers();

        careersPage.clickTeamsBlockIfDisplayed();

        JobsListPage jobsListPage = careersPage.clickSeeAllQAJobs();
        jobsListPage.filterByLocation("Istanbul, Turkiye");
        jobsListPage.filterByDepartment("Quality Assurance");

        List<String> positions = jobsListPage.getJobPositions();
        List<String> departments = jobsListPage.getJobDepartments();
        List<String> locations = jobsListPage.getJobLocations();

        Assert.assertFalse(positions.isEmpty(), "There should be at least one job listing");

        SoftAssert softAssert = new SoftAssert();

        for (String position : positions) {
            softAssert.assertTrue(position.toLowerCase().contains("quality assurance"),
                    "Position should contain 'Quality Assurance', but was: " + position);
        }
        for (String department : departments) {
            softAssert.assertTrue(department.toLowerCase().contains("quality assurance"),
                    "Department should contain 'Quality Assurance', but was: " + department);
        }
        for (String location : locations) {
            softAssert.assertTrue(location.toLowerCase().contains("istanbul, turkiye"),
                    "Location should contain 'Istanbul, Turkiye', but was: " + location);
        }

        softAssert.assertAll();
    }

    @Test(priority = 4, description = "Click View Role and verify redirect to Lever application page")
    @Description("Click 'View Role' button and verify that user is redirected to Lever application page")
    @Severity(SeverityLevel.NORMAL)
    public void testViewRoleRedirectsToLever() {
        HomePage homePage = new HomePage(driver);
        homePage.open();
        homePage.acceptCookies();

        CareersPage careersPage = new CareersPage(driver);
        careersPage.openQACareers();

        careersPage.clickTeamsBlockIfDisplayed();

        JobsListPage jobsListPage = careersPage.clickSeeAllQAJobs();
        jobsListPage.filterByLocation("Istanbul, Turkiye");
        jobsListPage.filterByDepartment("Quality Assurance");

        LeverApplicationPage leverPage = jobsListPage.clickViewRole();

        Assert.assertTrue(leverPage.isLeverPage(),
                "Should be redirected to Lever application page. Current URL: " + driver.getCurrentUrl());
    }
}
