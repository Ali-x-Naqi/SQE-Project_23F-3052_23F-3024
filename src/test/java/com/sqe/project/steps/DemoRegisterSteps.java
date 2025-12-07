/**
 * SQE Semester Project
 * Members: Ali Naqi (23F-3052), Wijdan Hyder (23F-3024)
 */

package com.sqe.project.steps;

import com.sqe.project.pages.DemoRegisterPage;
import com.sqe.project.utils.BaseClass;
import com.sqe.project.utils.ExcelUtil;
import com.sqe.project.utils.RedisUtil;
import io.cucumber.java.en.*;
import java.io.IOException;
import java.util.Map;

public class DemoRegisterSteps {
    
    DemoRegisterPage demoPage;
    Map<String, String> data;

    @Given("user navigates to {string}")
    public void user_navigates_to(String url) {
        BaseClass.setUpDriver();
        BaseClass.driver.get(url);
        demoPage = new DemoRegisterPage(BaseClass.driver);
    }

    @When("user enters personal details from Excel row {int}")
    public void user_enters_personal_details(Integer rowNum) throws IOException {
        data = ExcelUtil.getTestData("AutomationData.xlsx", "LoginData", rowNum - 1);
        
        String fName = data.get("firstName");
        String lName = data.get("lastName");
        String addr  = data.get("address");
        String mail  = data.get("email");
        String ph    = data.get("phone");
        
        demoPage.enterBasicDetails(fName, lName, addr, mail, ph);
    }

    @When("user selects gender and hobbies")
    public void user_selects_gender_and_hobbies() {
        demoPage.selectGenderAndHobbies();
    }

    // --- THIS WAS MISSING ---
    @When("user selects Country {string}")
    public void user_selects_country(String countryName) {
        // Calls the new method we made to click the Select2 dropdown
        demoPage.selectCountryFromList(countryName);
    }
    // ------------------------

    @When("user selects Skill {string}")
    public void user_selects_skill(String skill) {
        demoPage.selectSkills(skill);
    }

    @When("user sets DOB to {string} {string} {string}")
    public void user_sets_dob(String year, String month, String day) {
        demoPage.setDOB(year, month, day);
    }

    @When("user enters password from Excel row {int}")
    public void user_enters_password(Integer rowNum) {
        String pass = data.get("password");
        demoPage.enterPassword(pass); 
    }

    @When("user clicks Submit")
    public void user_clicks_submit() {
        demoPage.clickSubmit();
    }

    @Then("registration data is logged in Redis")
    public void registration_data_is_logged_in_redis() {
        String logMessage = "Registration_Success_for_" + data.get("email") + "_at_" + System.currentTimeMillis();
        RedisUtil.saveData("Last_Test_Execution", logMessage);
        System.out.println(">> Redis/Memurai Logged: " + RedisUtil.getData("Last_Test_Execution"));
    }
}

