package tests;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import Pages.AdminPage;
import Pages.LoginPage;
import base.BaseTest;
import base.screenshotUtil;

public class AdminTests extends BaseTest {
    LoginPage loginPage;
    AdminPage adminPage;

    @BeforeClass
    public void loginToApp() {
        driver.get("https://opensource-demo.orangehrmlive.com/");
        loginPage = new LoginPage(driver);
        loginPage.login("Admin", "admin123");
        adminPage = new AdminPage(driver);
    }

    @Test(priority = 1)
    public void testMenuCountAndClickAdmin() {
        int count = adminPage.getMenuCount();
        System.out.println("Menu items count: " + count);
        assert count == 12 : "Expected 12 menu items";
        adminPage.clickAdminMenu();
    }

    @Test(priority = 2)
    public void searchByUsername() throws InterruptedException {
        adminPage.searchByUsername("Admin");
        Thread.sleep(2000);
        
     screenshotUtil.takeScreenshot(driver, "SearchByUsername");
        String recordText = adminPage.getRecordCountText();
        System.out.println("Record found: " + adminPage.getRecordCountText());
        String onlyCount = adminPage.extractNumber(recordText);
        System.out.println("Record found (by Username): " + onlyCount);
        adminPage.refreshPage();
    }

    @Test(priority = 3)
    public void searchByUserRole() throws InterruptedException {
        adminPage.searchByDropdown(adminPage.getUserRoleLocator(), "Admin");
        Thread.sleep(2000);
        screenshotUtil.takeScreenshot(driver, "searchByUserRole");
        String recordText = adminPage.getRecordCountText();
        System.out.println("Record found (by Role): " + adminPage.getRecordCountText());
        String onlyCount = adminPage.extractNumber(recordText);
        System.out.println("Record found (by Role): " + onlyCount);
        adminPage.refreshPage();

    }

    @Test(priority = 4)
    public void searchByUserStatus() throws InterruptedException {
        adminPage.searchByDropdown(adminPage.getStatusLocator(), "Enabled");
        Thread.sleep(2000);
        screenshotUtil.takeScreenshot(driver, "searchByUserStatus");
        String recordText = adminPage.getRecordCountText();
        System.out.println("Record found (by status): " + adminPage.getRecordCountText());
        String onlyCount = adminPage.extractNumber(recordText);
        System.out.println("Record found (by Status): " + onlyCount);
        adminPage.refreshPage();

    }
}
