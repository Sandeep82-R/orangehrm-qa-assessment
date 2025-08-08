package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class PIMPage {
    WebDriver driver;

    By addEmployeeButton = By.xpath("//button[text()=' Add ']");
    By firstNameField = By.name("firstName");
    By lastNameField = By.name("lastName");
    By saveButton = By.xpath("//button[@type='submit']");
    By employeeListTab = By.linkText("Employee List");

    public PIMPage(WebDriver driver) {
        this.driver = driver;
    }

    public void clickAddEmployee() {
        driver.findElement(addEmployeeButton).click();
    }

    public void enterEmployeeName(String firstName, String lastName) {
        driver.findElement(firstNameField).sendKeys(firstName);
        driver.findElement(lastNameField).sendKeys(lastName);
    }

    public void saveEmployee() {
        driver.findElement(saveButton).click();
    }

    public void goToEmployeeList() {
        driver.findElement(employeeListTab).click();
    }
}
