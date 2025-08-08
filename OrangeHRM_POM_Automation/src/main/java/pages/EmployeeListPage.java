package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import java.util.List;
import org.openqa.selenium.WebElement;

public class EmployeeListPage {
    WebDriver driver;

    By employeeNames = By.xpath("//div[@role='row']//div[@role='cell'][3]");

    public EmployeeListPage(WebDriver driver) {
        this.driver = driver;
    }

    public boolean verifyEmployee(String name) {
        List<WebElement> names = driver.findElements(employeeNames);
        for (WebElement el : names) {
            if (el.getText().equalsIgnoreCase(name)) {
                System.out.println("Name Verified: " + name);
                return true;
            }
        }
        return false;
    }
}
