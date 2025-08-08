package Pages;

import org.openqa.selenium.*;
import java.util.List;

public class AdminPage {
    WebDriver driver;

    public AdminPage(WebDriver driver) {
        this.driver = driver;
    }

    private By menuItems = By.cssSelector("ul.oxd-main-menu li");
    private By adminMenu = By.xpath("//span[text()='Admin']");
    private By usernameField = By.xpath("(//input[contains(@class,'oxd-input oxd-input--active')])[2]");
    private By searchBtn = By.xpath("//button[@type='submit']");
    private By recordCount = By.xpath("//*[@id='app']/div[1]/div[2]/div[2]/div/div[2]/div[2]/div/span");
//    private By resetBtn = By.xpath("//button[text()='Reset']");
//    private By userRoleDropdown = By.xpath("(\"//div[@class='oxd-select-option']/span[text()='Admin']");
    private By userRoleDropdown = By.xpath("(//div[@class='oxd-select-wrapper'])[1]");
    private By statusDropdown = By.xpath("(//div[@class='oxd-select-wrapper'])[2]");

//    private By statusDropdown = By.xpath("//div[@class='oxd-select-option']/span[text()='Enabled']");
    private By dropdownOptions = By.xpath("//div[@role='listbox']//span");

    

    public int getMenuCount() {
        List<WebElement> items = driver.findElements(menuItems);
        return items.size();
    }

    public void clickAdminMenu() {
        driver.findElement(adminMenu).click();
    }

    public void searchByUsername(String username) {
        driver.findElement(usernameField).sendKeys(username);
        driver.findElement(searchBtn).click();
    }

    public void searchByDropdown(By dropdownLocator, String optionText) {
        driver.findElement(dropdownLocator).click();
        List<WebElement> options = driver.findElements(dropdownOptions);
        for (WebElement option : options) {
            if (option.getText().equalsIgnoreCase(optionText)) {
                option.click();
                break;
            }
        }
        driver.findElement(searchBtn).click();
    }

    public String getRecordCountText() {
        return driver.findElement(recordCount).getText();
    }
    public String extractNumber(String text) {
        return text.replaceAll("\\D+", "");  
        }
    public By getUserRoleLocator() {
        return userRoleDropdown;
    }

    public By getStatusLocator() {
        return statusDropdown;
    }
    public void refreshPage() {
        driver.navigate().refresh();
    }
}
