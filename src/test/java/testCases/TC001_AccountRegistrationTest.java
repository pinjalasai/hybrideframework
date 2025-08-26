package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;
import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;
import testBase.BaseClass;

public class TC001_AccountRegistrationTest extends BaseClass {

    @Test
    public void verify_account_registration() throws InterruptedException
    {
        logger.info("Starting TC001_AccountRegistrationTest.... ");
        try {
            HomePage hp = new HomePage(driver);
            hp.clickMyAccount();
            logger.info("Click on my account link");
            hp.clickRegister();
            logger.info("Click on my register link");

            AccountRegistrationPage reg = new AccountRegistrationPage(driver);
            logger.info("Started my execution test case ");
            reg.setTxtFirstname(randomeString().toUpperCase());
            reg.setTxtLastname(randomeString().toUpperCase());
            reg.setTxtEmail(randomeString() + "@gmail.com");
            reg.setTxtTelephone(randomNumaric());

            String password = randomAlphaNumaric();
            reg.setTxtPassword(password);
            reg.setTxtConfirmPassword(password);

            reg.setChkPolicy();
            Thread.sleep(3000);
            reg.setBtnContinue();
            String confmsg = reg.getConfirmationMsg();
            Assert.assertEquals(confmsg, "Your Account Has Been Created!");
            logger.info("Validate the displaying message....");
        }
        catch (Exception e){
            logger.error("Error Logs");
            //logger.debug("Debug Logs");
            Assert.fail();
        }
    }




}
