package com.smstestpages;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.smsbase.LoginBase;

import smsutil.TestReport;

/**
 * LoginPageUITest
 *
 * Purpose:
 * - Verify Login page UI elements
 * - Validate element visibility, position, and size
 * - Check responsive behavior on multiple screen resolutions
 *
 * Note:
 * - This class is strictly for UI testing
 * - Login functionality is NOT validated here
 */
public class LoginPageUITest extends LoginBase {

    // ================= UI LOCATORS =================
    // Locators for Login page UI elements

    By loginForm = By.tagName("form");                 // Login form container
    By emailField = By.id("data.email");               // Email input field
    By passwordField = By.id("data.password");         // Password input field
    By signInButton = By.xpath("//button[@type='submit']"); // Sign In button


    /**
     * @BeforeMethod
     *
     * Why this is used:
     * - When running TestNG suite, login tests may leave browser on dashboard
     * - UI tests must always start from Login page
     *
     * What it does:
     * - Opens Login page before every UI test execution
     * - Prevents element-not-found and stale state issues
     */
    @BeforeMethod
    public void openLoginPage() {
        driver.get("https://sms-admin.videostech.cloud/admin/login");
        System.out.println("===== UI TEST → Login Page Loaded =====");
    }


    /**
     * testLoginPageUIOnMultipleResolutions
     *
     * Purpose:
     * - Validate Login page UI on multiple screen sizes
     * - Ensure layout does not break on different resolutions
     */
    @Test
    public void testLoginPageUIOnMultipleResolutions() {

        // Create Extent report entry
        TestReport.test =
                TestReport.extent.createTest("Login Page UI – Display, Position & Size");

        // ================= SCREEN RESOLUTIONS =================
        // Common laptop, desktop, and tablet resolutions
        Dimension[] resolutions = {
            new Dimension(1920, 1080),  // Full HD desktop
            new Dimension(1366, 768),   // Most common laptop resolution
            new Dimension(1536, 864),   // Windows scaled resolution
            new Dimension(1440, 900),   // MacBook Air
            new Dimension(1280, 720),   // HD resolution
            new Dimension(1024, 768),   // Small laptops / tablets
            new Dimension(600, 1024),   // Tablet portrait
            new Dimension(768, 1024),   // iPad portrait
            new Dimension(800, 1280),
            new Dimension(810, 1080),
            new Dimension(834, 1112),
            new Dimension(834, 1194),
            new Dimension(900, 1440),
            new Dimension(1024, 1366),
            new Dimension(1200, 1920),
            new Dimension(1600, 2560)
        };

        // ================= LOOP THROUGH RESOLUTIONS =================
        for (Dimension resolution : resolutions) {

            System.out.println(
                "UI Test on Resolution: "
                + resolution.getWidth() + "x" + resolution.getHeight()
            );

            // Resize browser window
            driver.manage().window().setSize(resolution);

            // ================= FETCH UI ELEMENTS =================
            WebElement form = driver.findElement(loginForm);
            WebElement email = driver.findElement(emailField);
            WebElement password = driver.findElement(passwordField);
            WebElement loginBtn = driver.findElement(signInButton);

            // ================= DISPLAY VERIFICATION =================
            // Verify elements are visible on the screen
            Assert.assertTrue(form.isDisplayed(), "Login form not visible");
            Assert.assertTrue(email.isDisplayed(), "Email field not visible");
            Assert.assertTrue(password.isDisplayed(), "Password field not visible");
            Assert.assertTrue(loginBtn.isDisplayed(), "Sign In button not visible");

            // ================= POSITION VERIFICATION =================
            // Verify vertical order of elements
            Point formLoc = form.getLocation();
            Point emailLoc = email.getLocation();
            Point passLoc = password.getLocation();
            Point btnLoc = loginBtn.getLocation();

            Assert.assertTrue(emailLoc.getY() > formLoc.getY(),
                    "Email field position incorrect");
            Assert.assertTrue(passLoc.getY() > emailLoc.getY(),
                    "Password field position incorrect");
            Assert.assertTrue(btnLoc.getY() > passLoc.getY(),
                    "Button position incorrect");

            // ================= SIZE VERIFICATION =================
            // Verify minimum acceptable size of UI elements
            Assert.assertTrue(form.getSize().getWidth() > 200,
                    "Form width is too small");
            Assert.assertTrue(email.getSize().getHeight() > 30,
                    "Email field height is too small");
            Assert.assertTrue(password.getSize().getHeight() > 30,
                    "Password field height is too small");
            Assert.assertTrue(loginBtn.getSize().getHeight() > 30,
                    "Button height is too small");

            // Log success in Extent report
            TestReport.test.pass(
                "UI verified on resolution "
                + resolution.getWidth() + "x" + resolution.getHeight()
            );
        }
    }
}