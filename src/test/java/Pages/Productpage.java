package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Productpage {


    private WebDriver driver;

    private WebDriverWait wait;

    private By title = By.className("title");

    public Productpage(WebDriver driver ,WebDriverWait wait){

        this.driver=driver;
        this.wait=wait;
    }
    public String getPageTitle(){

        return wait.until(ExpectedConditions.visibilityOfElementLocated(title)).getText();
    }
}
