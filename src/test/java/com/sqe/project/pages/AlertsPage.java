/**
 * SQE Semester Project
 * Members: Ali Naqi (23F-3052), Wijdan Hyder (23F-3024)
 */

package com.sqe.project.pages;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class AlertsPage {
    WebDriver driver;

    // --- Menu Locators ---
    By switchToMenu = By.xpath("//a[contains(text(),'SwitchTo')]");
    By alertsLink = By.xpath("//a[contains(text(),'Alerts')]");

    // --- Page Locators ---
    By alertWithOkCancelTab = By.xpath("//a[contains(text(),'Alert with OK & Cancel')]");
    By confirmButton = By.xpath("//button[contains(text(),'click the button to display a confirm box')]");
    By resultMessage = By.id("demo");

    public AlertsPage(WebDriver driver) {
        this.driver = driver;
    }

    public void navigateToAlertsPage() {
        // Use JS Click directly on the Alerts link (Hidden in menu)
        // This avoids hover flakiness and "Element not interactable" errors
        WebElement alertsBtn = driver.findElement(alertsLink);
        ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].click();", alertsBtn);
        
        try { Thread.sleep(1000); } catch (InterruptedException e) {}
    }

    public void clickAlertWithOkCancelTab() {
        driver.findElement(alertWithOkCancelTab).click();
    }

    public void clickConfirmButton() {
        driver.findElement(confirmButton).click();
    }

    public void acceptAlert() {
        Alert alert = driver.switchTo().alert();
        String alertText = alert.getText();
        System.out.println("Alert Text was: " + alertText); 
        alert.accept();
    }
    
    public String getResultText() {
        return driver.findElement(resultMessage).getText();
    }
}
