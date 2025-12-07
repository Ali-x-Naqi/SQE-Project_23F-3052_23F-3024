/**
 * SQE Semester Project
 * Members: Ali Naqi (23F-3052), Wijdan Hyder (23F-3024)
 */

package com.sqe.project.pages;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ContactUsPage {
    WebDriver driver;

    // --- Header / Navigation Locators ---
    By contactUsLink = By.xpath("//a[contains(text(),'Contact us') or contains(text(),'Contact Us')]");
    
    // UPDATED LOCATOR: Uses '.' to handle the icon inside the button
    By homeButton = By.xpath("//a[contains(@class,'btn')][contains(.,'Home')]");

    // --- Form Locators ---
    By nameInput    = By.xpath("//input[@data-qa='name']");
    By emailInput   = By.xpath("//input[@data-qa='email']");
    By subjectInput = By.xpath("//input[@data-qa='subject']");
    By messageInput = By.id("message");
    By submitBtn    = By.xpath("//input[@data-qa='submit-button']");
    By successMsg   = By.xpath("//div[contains(@class,'status') and contains(text(),'Success!')]");

    public ContactUsPage(WebDriver driver) {
        this.driver = driver;
    }

    public void clickContactUsMenu() {
        driver.findElement(contactUsLink).click();
    }

    public void fillForm(String name, String email, String subject, String message) {
        driver.findElement(nameInput).sendKeys(name);
        driver.findElement(emailInput).sendKeys(email);
        driver.findElement(subjectInput).sendKeys(subject);
        driver.findElement(messageInput).sendKeys(message);
    }

    public void clickSubmit() {
        driver.findElement(submitBtn).click();
    }

    public void handleAlert() {
        Alert alert = driver.switchTo().alert();
        alert.accept();
    }

    public String getSuccessMessage() {
        return driver.findElement(successMsg).getText();
    }

    public void clickHomeButton() {
        driver.findElement(homeButton).click();
    }
}

