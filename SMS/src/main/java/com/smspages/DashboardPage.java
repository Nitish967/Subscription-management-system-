package com.smspages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class DashboardPage {

    private WebDriver driver;

    public DashboardPage(WebDriver driver) {
        this.driver = driver;
    }

    // ===== Dashboard Cards / Metrics =====
    public By registrationsCard = By.id("registrationsCard");
    public By conversionsCard = By.id("conversionsCard");
    public By retentionCard = By.id("retentionCard");
    public By churnRateCard = By.id("churnRateCard");

    // ===== Charts =====
    public By conversionsVsRetentionChart = By.id("conversionsRetentionChart");
    public By paymentDistributionChart = By.id("paymentDistributionChart");
    public By successFailureTrendsChart = By.id("successFailureTrendsChart");
    public By subscriberTimelineChart = By.id("subscriberTimelineChart");
    public By cohortRetentionChart = By.id("cohortRetentionChart");
    public By paymentHealthChart = By.id("paymentHealthChart");

    // ===== Buttons / Actions =====
    public By refreshButton = By.id("refreshDashboard");
    public By exportButton = By.id("exportDashboard");
    public By logoutBtn = By.xpath("//a[contains(text(),'Logout')]");

    // ===== Actions =====
    public void clickRefresh() {
        driver.findElement(refreshButton).click();
    }

    public void clickExport() {
        driver.findElement(exportButton).click();
    }

    public void logout() {
        driver.findElement(logoutBtn).click();
    }

    // ===== Get Element =====
    public WebElement getElement(By locator) {
        return driver.findElement(locator);
    }
}
