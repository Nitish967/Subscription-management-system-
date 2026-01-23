package com.smsbase;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

import io.github.bonigarcia.wdm.WebDriverManager;
import smsutil.TestReport;

public class LoginBase {

    protected WebDriver driver;

    @BeforeSuite
    public void setup() {

        TestReport.initReport();

        System.out.println("===== Browser Launching =====");

        // 🔥 AUTO MANAGE CHROMEDRIVER
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        // 🔥 LOGIN PAGE URL
        navigateToLoginPage();

        System.out.println("===== Login Page Launched Successfully =====");
    }

    @AfterSuite
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
        TestReport.flushReport();
        System.out.println("===== Browser Closed =====");
    }

    // 🔹 HELPER: Reset driver to login page anytime without quitting
    public void navigateToLoginPage() {
        if (driver != null) {
            driver.get("https://sms-admin.videostech.cloud/admin/login");
        }
    }
}
