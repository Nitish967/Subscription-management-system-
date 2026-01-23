package com.smstestpages;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.smsbase.LoginBase;
import com.smspages.DashboardPage;

import smsutil.TestReport;

public class DashboardPageUITest extends LoginBase {

    @Test(priority = 2, groups = {"ui"})
    public void validateDashboardUIOnResolutions() {

        TestReport.test = TestReport.extent.createTest("Dashboard UI on Multiple Resolutions");

        DashboardPage dash = new DashboardPage(driver);

        // Desktop, Tablet, MacBook
        Dimension[] resolutions = {
                new Dimension(1920,1080), new Dimension(1600,900), new Dimension(1366,768),
                new Dimension(1536,864), new Dimension(1440,900), new Dimension(1280,720),
                new Dimension(1024,768), // Desktop

                new Dimension(768,1024), new Dimension(1024,768), new Dimension(800,1280),
                new Dimension(810,1080), new Dimension(834,1112), new Dimension(834,1194), // Tablet

                new Dimension(1280,800), new Dimension(1440,900), new Dimension(1600,2560),
                new Dimension(1680,1050), new Dimension(2560,1600) // MacBook
        };

        By[] elementsToCheck = {
                dash.registrationsCard, dash.conversionsCard, dash.retentionCard, dash.churnRateCard,
                dash.conversionsVsRetentionChart, dash.paymentDistributionChart, dash.successFailureTrendsChart,
                dash.subscriberTimelineChart, dash.cohortRetentionChart, dash.paymentHealthChart
        };

        for(Dimension res : resolutions) {
            System.out.println("Testing resolution: " + res.getWidth() + "x" + res.getHeight());
            driver.manage().window().setSize(res);

            for(By locator : elementsToCheck) {
                WebElement elem = dash.getElement(locator);
                Assert.assertTrue(elem.isDisplayed(), "Element not visible: " + locator.toString());

                Point loc = elem.getLocation();
                Dimension size = elem.getSize();
                Assert.assertTrue(loc.getX() > 0 && loc.getY() > 0, "Element out of visible area: " + locator.toString());
                Assert.assertTrue(size.getWidth() > 50 && size.getHeight() > 30, "Element size too small: " + locator.toString());
            }
        }

        TestReport.test.pass("Dashboard UI verified on multiple resolutions (Desktop, Tablet, MacBook)");
    }
}
