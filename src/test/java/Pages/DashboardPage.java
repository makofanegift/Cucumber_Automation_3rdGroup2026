package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.openqa.selenium.support.ui.ExpectedConditions.visibilityOf;

public class DashboardPage  extends  BasePage{

    @FindBy(xpath = "//span[text()='Welcome']")
    WebElement verifySuccessfulLoginXpath;


    public DashboardPage(WebDriver driver){
        super(driver);

    }

    public void verifyUserLoggedInSuccessfully(){
        waitVisibilityOf(verifySuccessfulLoginXpath);
        verifyWebElelementIsDisplayed(verifySuccessfulLoginXpath);
    }

}
