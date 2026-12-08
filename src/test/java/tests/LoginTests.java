package tests;

import Base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import utils.ExcelUtils;
import Pages.Loginpage;
import Pages.Productpage;

public class LoginTests extends BaseTest {

    @DataProvider(name = "loginData")
    public Object[][] loginData() throws Exception {

        return ExcelUtils.getTestData("src/test/resources/Testdata/Logindata.xlsx", "Logindata");
    }
    @Test(dataProvider = "loginData")
    public void testLogin(String testCase, String username, String password, String expected) {

        Loginpage loginPage = new Loginpage(driver, wait);

        loginPage.login(username, password);

        if (expected.equalsIgnoreCase("success")) {
            Productpage productsPage = new Productpage(driver, wait);

            Assert.assertEquals(productsPage.getPageTitle(), "Products", testCase + " should log in");
        }

        else {
            String error = loginPage.getErrorText();
            Assert.assertFalse(error.isEmpty(), testCase + " should show an error");
        }

        System.out.println(testCase + " passed");
    }
}
