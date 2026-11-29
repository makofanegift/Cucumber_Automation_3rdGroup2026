package Steps;

import Utils.BrowserFactory;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import org.openqa.selenium.WebDriver;

import static Utils.BrowserFactory.startBrowser;

public class Hooks {

    private static WebDriver DRIVER;

    @Before
    public void openBrowser() {

        DRIVER = startBrowser("chrome", "https://ndosisimplifiedautomation.vercel.app/");

    }

    static WebDriver getDriver(){
        WebDriver driver = DRIVER;

        if(driver == null){
            throw new IllegalStateException("The driver has not been started.");
        }
        return driver;
    }

    @After
    public void closeBrowser(){
        WebDriver driver = DRIVER;

        if(driver != null){
            driver.quit();

        }

    }
}
