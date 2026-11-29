package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;


public class HomePage extends BasePage {

    @FindBy(xpath = "//span[text()='Login']")
    WebElement loginButtonByxpath;

    public HomePage (WebDriver driver){
        super(driver);

    }
    public void verifyHomePageIsDisplayed(){
        waitVisibilityOf(loginButtonByxpath);
        verifyWebElelementIsDisplayed(loginButtonByxpath);

    }
    public void clickLoginButton(){
        click(loginButtonByxpath);


    }


}
