package com.smstestpages;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.smsbase.LoginBase;
import com.smspages.DashboardPage;

import smsutil.TestReport;

public class DashboardPageTest extends LoginBase {

    @Test(priority = 1, groups = {"functional"})
    public void dashboardFunctionalFlow() {

        TestReport.test = TestReport.extent.createTest("Dashboard Functional Test");

        DashboardPage dash = new DashboardPage(driver);

        // Check all cards are displayed
        Assert.assertTrue(dash.getElement(dash.registrationsCard).isDisplayed(), "Registrations card missing");
        Assert.assertTrue(dash.getElement(dash.conversionsCard).isDisplayed(), "Conversions card missing");
        Assert.assertTrue(dash.getElement(dash.retentionCard).isDisplayed(), "Retention card missing");
        Assert.assertTrue(dash.getElement(dash.churnRateCard).isDisplayed(), "Churn Rate card missing");

        // Check all charts
        Assert.assertTrue(dash.getElement(dash.conversionsVsRetentionChart).isDisplayed(), "Conversions Vs Retention chart missing");
        Assert.assertTrue(dash.getElement(dash.paymentDistributionChart).isDisplayed(), "Payment Distribution chart missing");
        Assert.assertTrue(dash.getElement(dash.successFailureTrendsChart).isDisplayed(), "Success vs Failure Trends chart missing");

        // Click refresh & export
        dash.clickRefresh();
        dash.clickExport();

        TestReport.test.pass("Dashboard functional flow verified");
    }
}