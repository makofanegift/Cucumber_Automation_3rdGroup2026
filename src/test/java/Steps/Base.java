package Steps;

import Pages.BasePage;
import Pages.DashboardPage;
import Pages.HomePage;
import Pages.LoginPage;
import Utils.BrowserFactory;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public class Base {

    final WebDriver driver;

    final HomePage homePage;
    final LoginPage loginPage;
    final DashboardPage dashboardPage;

    public Base(){
        driver = Hooks.getDriver();
        homePage = PageFactory.initElements(driver, HomePage.class);
        loginPage = PageFactory.initElements(driver, LoginPage.class);
        dashboardPage = PageFactory.initElements(driver, DashboardPage.class);

    }

}
