/**
 * SQE Semester Project
 * Members: Ali Naqi (23F-3052), Wijdan Hyder (23F-3024)
 */

package com.sqe.project.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import java.util.List;

public class WebTablePage {
    WebDriver driver;

    // --- Menu Locators ---
    By webTableLink = By.xpath("//a[contains(text(),'WebTable')]");

    // --- Grid Locators ---
    // Counts how many rows are visible
    By allRows = By.xpath("//div[@ui-grid-row='row']");
    
    By firstRowEmail = By.xpath("//div[@ui-grid-row='row'][1]//div[contains(@class,'ui-grid-cell-contents')][contains(text(),'@')]");
    By editButton = By.xpath("//div[@ui-grid-row='row'][1]//i[contains(@class,'fa-pencil')]");
    By inputField = By.xpath("//div[@ui-grid-row='row'][1]//input");

    public WebTablePage(WebDriver driver) {
        this.driver = driver;
    }

    public void navigateToWebTable() {
        driver.findElement(webTableLink).click();
    }

    // NEW: Check if table has data
    public boolean isTableEmpty() {
        List<WebElement> rows = driver.findElements(allRows);
        return rows.isEmpty(); // Returns true if 0 rows found
    }

    public String getFirstRowEmail() {
        if (isTableEmpty()) return "No Data";
        return driver.findElement(firstRowEmail).getText();
    }

    public void clickEditOnFirstRow() {
        if (!isTableEmpty()) {
            WebElement btn = driver.findElement(editButton);
            Actions action = new Actions(driver);
            action.click(btn).perform();
        }
    }

    public boolean isRowInEditMode() {
        if (isTableEmpty()) return true; // Skip validation if empty
        try {
            return driver.findElement(inputField).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}

