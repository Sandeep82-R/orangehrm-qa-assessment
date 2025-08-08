package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;

public class DashboardPage {
    WebDriver driver;

    By pimMenu = By.xpath("//span[text()='PIM']");
    By logoutDropdown = By.className("oxd-userdropdown-tab");
    By logoutButton = By.xpath("//a[text()='Logout']");

    public DashboardPage(WebDriver driver) {
        this.driver = driver;
    }

    public void navigateToPIM() {
        driver.findElement(pimMenu).click();
    }

    public void logout() {
        driver.findElement(logoutDropdown).click();
        driver.findElement(logoutButton).click();
    }
}
