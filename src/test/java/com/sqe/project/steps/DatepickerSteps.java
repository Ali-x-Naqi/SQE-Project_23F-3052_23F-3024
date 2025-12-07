/**
 * SQE Semester Project
 * Members: Ali Naqi (23F-3052), Wijdan Hyder (23F-3024)
 */

package com.sqe.project.steps;

import com.sqe.project.pages.DatepickerPage;
import com.sqe.project.utils.BaseClass;
import com.sqe.project.utils.RedisUtil;
import io.cucumber.java.en.*;
import org.testng.Assert;

public class DatepickerSteps {
    
    DatepickerPage datePage;

    @When("user navigates to Widgets -> Datepicker")
    public void user_navigates_to_datepicker() throws InterruptedException {
        datePage = new DatepickerPage(BaseClass.driver);
        Thread.sleep(1000);
        datePage.navigateToDatepickerPage();
    }

    @When("user opens the calendar")
    public void user_opens_calendar() throws InterruptedException {
        Thread.sleep(1000);
        datePage.openCalendar();
    }

    @When("user selects the day {string} from the calendar")
    public void user_selects_day(String day) throws InterruptedException {
        Thread.sleep(1000); // Visual wait to see calendar open
        datePage.pickDay(day);
        Thread.sleep(1000); // Visual wait to see selection
    }

    @Then("the date field should contain {string}")
    public void verify_date(String day) {
        String fullDate = datePage.getSelectedDate();
        System.out.println(">> Selected Date: " + fullDate);
        
        // The date format is usually MM/DD/YYYY, e.g., "12/25/2025"
        // We verify that our day "25" is inside that string
        Assert.assertTrue(fullDate.contains("/" + day + "/"), 
            "Date not selected correctly! Found: " + fullDate);
    }

    @Then("datepicker test result is logged in Redis")
    public void log_redis() {
        RedisUtil.saveData("Last_Datepicker_Test", "Passed_" + System.currentTimeMillis());
        System.out.println(">> Redis Logged: " + RedisUtil.getData("Last_Datepicker_Test"));
    }
}

