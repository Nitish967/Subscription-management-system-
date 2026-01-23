package com.smstestpages;

import java.time.Duration;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.smsbase.LoginBase;
import smsutil.TestReport;

public class LoginPageTest extends LoginBase {

    // ----------- LOCATORS -----------
    By emailField = By.xpath("//input[@id='data.email']");
    By passwordField = By.xpath("//input[@id='data.password']");
    By signInBtn = By.xpath("//span[normalize-space()='Sign in']");
    By rememberMeCheckbox = By.id("data.remember");
    By logoutBtn = By.xpath("//a[contains(text(),'Logout')]");

    // ----------- TEST DATA -----------
    String validEmail = "admin@vive.movie";
    String validPassword = "password";

    WebDriverWait wait;

    // ----------------------------
    // INIT WAIT BEFORE EACH TEST
    // ----------------------------
    @BeforeMethod(alwaysRun = true)
    public void initWait() {
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // ----------------------------
    // UI TEST → ONLY ELEMENT CHECK
    // ----------------------------
    @Test(priority = 1, groups = {"ui"})
    public void verifyLoginPageUI() {
        TestReport.test = TestReport.extent.createTest("Login Page UI Check");
        Assert.assertTrue(driver.findElement(emailField).isDisplayed(), "Email field not displayed");
        Assert.assertTrue(driver.findElement(passwordField).isDisplayed(), "Password field not displayed");
        Assert.assertTrue(driver.findElement(signInBtn).isDisplayed(), "Sign in button not displayed");
        TestReport.test.pass("Login page UI verified successfully");
    }

    // ----------------------------
    // NEGATIVE LOGIN TESTS
    // ----------------------------
    
    @Test(priority = 2, groups = {"negative"})
    public void blankCredentials() {
        TestReport.test = TestReport.extent.createTest("Blank Email & Password");
        clickCheckboxIfPresent();
        clearAndType(emailField, "");
        clearAndType(passwordField, "");
        clickSignIn();
        wait.until(ExpectedConditions.urlContains("login"));
        Assert.assertTrue(driver.getCurrentUrl().contains("login"));
        TestReport.test.pass("Blank credentials validation verified");
    }

    @Test(priority = 3, groups = {"negative"})
    public void invalidCredentials() {
        TestReport.test = TestReport.extent.createTest("Invalid Email + Password");
        clearAndType(emailField, "wrong@domain.com");
        clearAndType(passwordField, "123456");
        clickSignIn();
        wait.until(ExpectedConditions.urlContains("login"));
        Assert.assertTrue(driver.getCurrentUrl().contains("login"));
        TestReport.test.pass("Invalid credentials rejected");
    }

    @Test(priority = 4, groups = {"negative"})
    public void specialCharacterCredentials() {
        TestReport.test = TestReport.extent.createTest("Special Characters in Email/Password");
        clearAndType(emailField, "!@#$%^&*()");
        clearAndType(passwordField, "`~<>?");
        clickSignIn();
        wait.until(ExpectedConditions.urlContains("login"));
        Assert.assertTrue(driver.getCurrentUrl().contains("login"));
        TestReport.test.pass("Special character credentials rejected");
    }

    @Test(priority = 5, groups = {"negative"})
    public void numericEmailCredentials() {
        TestReport.test = TestReport.extent.createTest("Numeric Email Invalid Login");
        clearAndType(emailField, "123456@domain.com");
        clearAndType(passwordField, "password123");
        clickSignIn();
        wait.until(ExpectedConditions.urlContains("login"));
        Assert.assertTrue(driver.getCurrentUrl().contains("login"));
        TestReport.test.pass("Numeric email credentials rejected");
    }

    @Test(priority = 6, groups = {"negative"})
    public void randomInvalidPasswords() {
        TestReport.test = TestReport.extent.createTest("Multiple Random Invalid Passwords");
        boolean allRejected = true;

        for (int i = 1; i <= 20; i++) { // 20 attempts for demo
            String randomPwd = "Test@" + new Random().nextInt(99999);
            clearAndType(emailField, validEmail);
            clearAndType(passwordField, randomPwd);
            clickSignIn();
            wait.until(ExpectedConditions.urlContains("login"));
            if (!driver.getCurrentUrl().contains("login")) {
                allRejected = false;
            }
        }

        Assert.assertTrue(allRejected, "Some invalid passwords were accepted");
        TestReport.test.pass("Random invalid passwords correctly rejected");
    }

    // ----------------------------
    // POSITIVE LOGIN TEST
    // ----------------------------
    @Test(priority = 7, groups = {"positive"})
    public void validLogin() {
        TestReport.test = TestReport.extent.createTest("Valid Login");
        clearAndType(emailField, validEmail);
        clearAndType(passwordField, validPassword);
        clickSignIn();

        // ✅ Wait until dashboard loads
        wait.until(ExpectedConditions.urlContains("dashboard"));
        Assert.assertTrue(driver.getCurrentUrl().toLowerCase().contains("dashboard"),
                "Dashboard not loaded");

        TestReport.test.pass("Login successful and dashboard loaded");

        // 🔹 Logout for next test
        driver.findElement(logoutBtn).click();
        wait.until(ExpectedConditions.urlContains("login"));
    }

    // ----------------------------
    // HELPER METHODS
    // ----------------------------
    private void clickSignIn() {
        driver.findElement(signInBtn).click();
    }

    private void clearAndType(By locator, String value) {
        wait.until(ExpectedConditions.elementToBeClickable(locator)); // wait for field ready
        driver.findElement(locator).clear();
        driver.findElement(locator).sendKeys(value);
    }

    private void clickCheckboxIfPresent() {
        try {
            wait.until(ExpectedConditions.presenceOfElementLocated(rememberMeCheckbox));
            if (driver.findElement(rememberMeCheckbox).isDisplayed() &&
                driver.findElement(rememberMeCheckbox).isEnabled() &&
                !driver.findElement(rememberMeCheckbox).isSelected()) {
                driver.findElement(rememberMeCheckbox).click();
            }
        } catch (Exception e) {
            System.out.println("Checkbox not present");
        }
    }

}
