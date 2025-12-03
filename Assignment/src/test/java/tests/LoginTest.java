package tests;

import base.BaseTest;
import base.DriverManager;
import pages.LoginPage;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test
    public void validLoginTest() {
        LoginPage loginPage = new LoginPage();
        loginPage.loginToPOS();
    }}