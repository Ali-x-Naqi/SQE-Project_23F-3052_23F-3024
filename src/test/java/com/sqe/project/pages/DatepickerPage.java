/**
 * SQE Semester Project
 * Members: Ali Naqi (23F-3052), Wijdan Hyder (23F-3024)
 */

package com.sqe.project.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class DatepickerPage {
    WebDriver driver;

    // --- Menu Locators ---
    By widgetsMenu = By.xpath("//a[contains(text(),'Widgets')]");
    By datepickerLink = By.xpath("//a[contains(text(),'Datepicker')]");

    // --- Datepicker Locators ---
    By dateInput = By.id("datepicker1");
    
    // The specific logic to find a day in the jQuery UI calendar
    String dayXpathTemplate = "//div[@id='ui-datepicker-div']//table//a[text()='%s']";

    public DatepickerPage(WebDriver driver) {
        this.driver = driver;
    }

    public void navigateToDatepickerPage() {
        Actions action = new Actions(driver);
        WebElement menu = driver.findElement(widgetsMenu);
        action.moveToElement(menu).perform();
        
        try { Thread.sleep(500); } catch (Exception e) {}
        
        driver.findElement(datepickerLink).click();
    }

    public void openCalendar() {
        driver.findElement(dateInput).click();
    }

    public void pickDay(String day) {
        // Create the dynamic XPath for the specific day (e.g., "25")
        String finalXpath = String.format(dayXpathTemplate, day);
        WebElement dayElement = driver.findElement(By.xpath(finalXpath));
        
        // Use JS Click to bypass Ads/Iframes blocking the calendar
        ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].click();", dayElement);
    }

    public String getSelectedDate() {
        return driver.findElement(dateInput).getAttribute("value");
    }
}
