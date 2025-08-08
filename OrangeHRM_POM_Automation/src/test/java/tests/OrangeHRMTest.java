package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import pages.LoginPage;
import pages.DashboardPage;
import pages.PIMPage;
import pages.EmployeeListPage;

public class OrangeHRMTest {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        Thread.sleep(2000);

        LoginPage login = new LoginPage(driver);
        login.enterUsername("Admin");
        login.enterPassword("admin123");
        login.clickLogin();
        Thread.sleep(2000);

        DashboardPage dashboard = new DashboardPage(driver);
        dashboard.navigateToPIM();
        Thread.sleep(2000);

        PIMPage pim = new PIMPage(driver);
        String[][] employees = {{"John","Doe"}, {"Jane","Smith"}, {"Alice","Brown"}};

        for (String[] emp : employees) {
            pim.clickAddEmployee();
            Thread.sleep(1000);
            pim.enterEmployeeName(emp[0], emp[1]);
            pim.saveEmployee();
            Thread.sleep(2000);
            dashboard.navigateToPIM();
        }

        pim.goToEmployeeList();
        Thread.sleep(2000);

        EmployeeListPage empList = new EmployeeListPage(driver);
        for (String[] emp : employees) {
            empList.verifyEmployee(emp[0]);
        }

        dashboard.logout();
        driver.quit();
    }
}
