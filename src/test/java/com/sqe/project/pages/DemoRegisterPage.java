/**
 * SQE Semester Project
 * Members: Ali Naqi (23F-3052), Wijdan Hyder (23F-3024)
 */

package com.sqe.project.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class DemoRegisterPage {
    WebDriver driver;

    // --- Locators ---
    By firstName = By.xpath("//input[@placeholder='First Name']");
    By lastName = By.xpath("//input[@placeholder='Last Name']");
    By address = By.tagName("textarea");
    By email = By.cssSelector("input[type='email']");
    By phone = By.cssSelector("input[type='tel']");
    By genderMale = By.xpath("//input[@value='Male']");
    By hobbiesCricket = By.id("checkbox1");
    By skillsDropdown = By.id("Skills");

    // --- THE ACTUAL COUNTRY DROPDOWN (Select2) ---
    // 1. The Container (The box you click first)
    By select2Container = By.xpath("//span[@role='combobox']"); 
    
    // 2. The Search Box (In case we need to type to filter)
    By searchBox = By.className("select2-search__field");

    By yearBox = By.id("yearbox");
    By monthBox = By.xpath("//select[@placeholder='Month']");
    By dayBox = By.id("daybox");
    By password = By.id("firstpassword");
    By confirmPassword = By.id("secondpassword");
    By submitBtn = By.id("submitbtn");

    public DemoRegisterPage(WebDriver driver) {
        this.driver = driver;
    }

    public void enterBasicDetails(String fName, String lName, String addr, String mail, String ph) {
        driver.findElement(firstName).sendKeys(fName);
        driver.findElement(lastName).sendKeys(lName);
        driver.findElement(address).sendKeys(addr);
        driver.findElement(email).sendKeys(mail);
        driver.findElement(phone).sendKeys(ph);
    }

    public void selectGenderAndHobbies() {
        driver.findElement(genderMale).click();
        driver.findElement(hobbiesCricket).click();
    }

    public void selectSkills(String skill) {
        new Select(driver.findElement(skillsDropdown)).selectByVisibleText(skill);
    }

    // --- NEW METHOD: Click Dropdown -> Find Country in List -> Click it ---
    public void selectCountryFromList(String countryName) {
        // 1. Click the dropdown container to open the list
        driver.findElement(select2Container).click();
        
        // 2. Locate the specific country in the generated list
        // Based on your screenshot, the results are in a <ul> with id='select2-country-results'
        // We use a dynamic XPath to find the <li> with the exact text
        String dynamicXpath = "//ul[@id='select2-country-results']/li[text()='" + countryName + "']";
        
        // 3. Click the country
        driver.findElement(By.xpath(dynamicXpath)).click();
    }

    public void setDOB(String y, String m, String d) {
        new Select(driver.findElement(yearBox)).selectByValue(y);
        new Select(driver.findElement(monthBox)).selectByValue(m);
        new Select(driver.findElement(dayBox)).selectByValue(d);
    }

    public void enterPassword(String pass) {
        driver.findElement(password).sendKeys(pass);
        driver.findElement(confirmPassword).sendKeys(pass);
    }

    public void clickSubmit() {
        driver.findElement(submitBtn).click();
    }
}

