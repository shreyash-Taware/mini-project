package tests;

import Base.BaseTest;
import org.testng.annotations.Test;
import Pages.LoginPage;
import Pages.AdminPage;
import Pages.JobPage;
import Pages.LocationPage;
import Pages.SkillPage;
import Utlis.ConfigReader;

public class SkillManagementTest extends BaseTest {
    LoginPage loginPage;
    AdminPage adminPage;
    JobPage jobPage;
    LocationPage locationPage;
    SkillPage skillPage;

    @Test(priority = 1)
    public void testLogin() {
        loginPage = new LoginPage(driver);
        adminPage = new AdminPage(driver);
        jobPage = new JobPage(driver);
        locationPage = new LocationPage(driver);
        skillPage = new SkillPage(driver);

        loginPage.login(ConfigReader.getProperty("username"), ConfigReader.getProperty("password"));
    }

    @Test(priority = 2, dependsOnMethods = "testLogin")
    public void testJobCategory() {
        adminPage.goToJobCategories();
        jobPage.addJobCategory("Test Engineer");
        jobPage.deleteJobCategory("Test Engineer");  
    }

    @Test(priority = 3, dependsOnMethods = "testLogin")
    public void testLocation() {
        adminPage.goToLocations();
        locationPage.addLocation("Shreyash", "India");
        locationPage.deleteLocation("Shreyash");      
    }

    @Test(priority = 4, dependsOnMethods = "testLogin")
    public void testSkills() {
        adminPage.goToSkills();
        skillPage.addSkill("Testing Demo");
        skillPage.deleteSkill("Testing Demo");        
    }

    @Test(priority = 5, dependsOnMethods = {"testJobCategory","testLocation","testSkills"})
    public void testLogout() {
        adminPage.logout();   // ✅ logout at the end
    }
}
