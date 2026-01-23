package com.smstestpages;

import java.util.Random;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

import com.smsbase.LoginBase;

import smsutil.TestReport;

public class LoginPageTest extends LoginBase {

    // ----------- LOCATORS -----------
    By emailField = By.xpath("//input[@id='data.email']");
    By passwordField = By.xpath("//input[@id='data.password']");
    By signInBtn = By.xpath("//span[normalize-space()='Sign in']");
    By rememberMeCheckbox = By.xpath("//input[@type='checkbox']");
    By logoutBtn = By.xpath("//a[contains(text(),'Logout')]");

    // ----------- TEST DATA -----------
    String validEmail = "vive@admin.movie";
    String validPassword = "password";

    /* ======================================================
       FLOW 1 : BLANK EMAIL & PASSWORD
       ====================================================== */
    @Test(priority = 1, groups = {"negative"})
    public void blankEmailPassword_CheckedCheckbox() {

        TestReport.test = TestReport.extent.createTest("Blank Email & Password");
        System.out.println("FLOW 1 → Blank email & password");

        clickCheckboxIfPresent();
        clearAndType(emailField, "");
        clearAndType(passwordField, "");
        clickSignIn();

        Assert.assertTrue(driver.getCurrentUrl().contains("login"));
        TestReport.test.pass("Blank credentials validation verified");
    }

    /* ======================================================
       FLOW 2 : INVALID EMAIL + INVALID PASSWORD
       ====================================================== */
    @Test(priority = 2, groups = {"negative", "security"})
    public void invalidEmailInvalidPassword() {

        TestReport.test = TestReport.extent.createTest("Invalid Email + Invalid Password");
        System.out.println("FLOW 2 → Invalid email & password");

        clearAndType(emailField, "abc");
        clearAndType(passwordField, "123");
        clickSignIn();

        Assert.assertTrue(driver.getCurrentUrl().contains("login"));
        TestReport.test.pass("Invalid credentials rejected");
    }

    /* ======================================================
       FLOW 3 : SPECIAL CHARACTER EMAIL & PASSWORD
       ====================================================== */
    @Test(priority = 3, groups = {"security"})
    public void specialCharacterEmailPassword() {

        TestReport.test = TestReport.extent.createTest("Special Character Credentials");
        System.out.println("FLOW 3 → Special character inputs");

        clearAndType(emailField, "@@##$$");
        clearAndType(passwordField, "!@#Abc123$%");
        clickSignIn();

        Assert.assertTrue(driver.getCurrentUrl().contains("login"));
        TestReport.test.pass("Special character validation verified");
    }

    /* ======================================================
       FLOW 4 : 50 RANDOM INVALID PASSWORDS
       ====================================================== */
    @Test(priority = 4, groups = {"security", "load"})
    public void multipleRandomInvalidPasswords() {

        TestReport.test = TestReport.extent.createTest("50 Random Invalid Passwords");

        boolean allRejected = true;

        for (int i = 1; i <= 50; i++) {

            String randomPwd = "Test@" + new Random().nextInt(99999);
            System.out.println("Attempt " + i + " → " + randomPwd);

            clearAndType(emailField, validEmail);
            clearAndType(passwordField, randomPwd);
            clickSignIn();

            if (!driver.getCurrentUrl().contains("login")) {
                allRejected = false;
                System.out.println("❌ Invalid password accepted: " + randomPwd);
            }

            driver.get("https://sms-admin.videostech.cloud/admin/login");
        }

        Assert.assertTrue(allRejected, "Some invalid passwords were accepted");
        TestReport.test.pass("50 invalid password attempts completed");
    }

    /* ======================================================
       FLOW 5 : POSITIVE LOGIN (with dashboard wait & refresh)
       ====================================================== */
    @Test(priority = 5, groups = {"positive"})
    public void validLogin() {

        TestReport.test = TestReport.extent.createTest("Valid Login");
        System.out.println("FLOW 5 → Valid login");

        clearAndType(emailField, validEmail);
        clearAndType(passwordField, validPassword);
        clickSignIn();

        // ✅ Verify dashboard loaded
        Assert.assertTrue(
                driver.getCurrentUrl().toLowerCase().contains("dashboard"),
                "Dashboard not loaded"
        );

        TestReport.test.pass("Login successful");

        // 🔹 Wait on dashboard for stability before logout
        try {
            Thread.sleep(3000); // 3 seconds wait
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // 🔹 Refresh dashboard to ensure full load
        driver.navigate().refresh();

        // 🔹 Logout after stable dashboard
        driver.findElement(logoutBtn).click();
    }

    /* ======================================================
       FLOW 6 : LOAD TEST – LOGIN LOGOUT 300 TIMES
       ====================================================== */
    @Test(priority = 6, groups = {"load"})
    public void loginLogout_300Iterations() {

        TestReport.test = TestReport.extent.createTest("LOAD TEST – 300 Login Logout");

        boolean allPassed = true;

        for (int i = 1; i <= 300; i++) {

            System.out.println("LOAD ITERATION → " + i);

            clearAndType(emailField, validEmail);
            clearAndType(passwordField, validPassword);
            clickSignIn();

            if (!driver.getCurrentUrl().contains("dashboard")) {
                allPassed = false;
                System.out.println("❌ Login failed at iteration " + i);
                driver.get("https://sms-admin.videostech.cloud/admin/login");
                continue;
            }

            driver.findElement(logoutBtn).click();

            if (!driver.getCurrentUrl().contains("login")) {
                allPassed = false;
                System.out.println("❌ Logout failed at iteration " + i);
            }
        }

        Assert.assertTrue(allPassed, "Login/Logout failed in load iterations");
        TestReport.test.pass("300 login-logout iterations completed");

        driver.get("https://sms-admin.videostech.cloud/admin/login");
    }

    /* ======================================================
       AFTER EACH TEST
       ====================================================== */
    @AfterMethod
    public void resetToLoginPage() {
        driver.get("https://sms-admin.videostech.cloud/admin/login");
    }

    /* ======================================================
       HELPER METHODS
       ====================================================== */
    private void clickSignIn() {
        driver.findElement(signInBtn).click();
    }

    private void clearAndType(By locator, String value) {
        driver.findElement(locator).clear();
        driver.findElement(locator).sendKeys(value);
    }

    private void clickCheckboxIfPresent() {
        try {
            if (!driver.findElement(rememberMeCheckbox).isSelected()) {
                driver.findElement(rememberMeCheckbox).click();
            }
        } catch (Exception e) {
            System.out.println("Checkbox not present");
        }
    }
}