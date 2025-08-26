package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage{

    public HomePage(WebDriver driver)
    {

        super(driver);
    }
    @FindBy(xpath = "//span[normalize-space()='My Account']")
    WebElement InKMyaccount;
    @FindBy(xpath = "//a[normalize-space()='Register']")
    WebElement InKRegister;
    @FindBy(xpath = "//a[normalize-space()='Login']")
    WebElement InkLogin;

    public void clickMyAccount()
    {
        InKMyaccount.click();
    }
    public void clickRegister()
    {
        InKRegister.click();
    }
    public void clickLogin(){
        InkLogin.click();
    }
}
