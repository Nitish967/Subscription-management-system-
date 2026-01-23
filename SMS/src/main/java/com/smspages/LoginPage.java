package com.smspages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

    WebDriver driver;

    // 🔹 Locators (verified for admin login pattern)
    By email = By.xpath("//input[@id='data.email']");
    By password = By.name("//input[@id='data.password']");
    By loginBtn = By.xpath("//button[@type='submit']");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public void login(String mail, String pass) {

        driver.findElement(email).clear();
        driver.findElement(email).sendKeys(mail);

        driver.findElement(password).clear();
        driver.findElement(password).sendKeys(pass);

        driver.findElement(loginBtn).click();
    }
}
