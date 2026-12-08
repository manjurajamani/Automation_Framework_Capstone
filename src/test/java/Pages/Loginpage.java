package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Loginpage {

    private WebDriver driver;
    private WebDriverWait wait;

    private By usernamebox = By.id("user-name");

    private  By passwordbox = By.id("password");

    private  By Loginbutton = By.id("login-button");

    private  By errorMessage = By.cssSelector("h3[data-test='error']");

    public Loginpage(WebDriver driver,WebDriverWait wait){

        this.driver = driver;
        this.wait = wait;
    }

    public void login(String username, String password) {

        wait.until(ExpectedConditions.visibilityOfElementLocated(usernamebox)).sendKeys(username);

        driver.findElement(passwordbox).sendKeys(password);

        driver.findElement(Loginbutton).click();
    }

    public String getErrorText(){

        return wait.until(ExpectedConditions.visibilityOfElementLocated(errorMessage)).getText();

    }
}
