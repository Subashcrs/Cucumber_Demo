package stepDefination;

import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.WebDriver;
import pageObjects.AddCustomerPage;
import pageObjects.LoginPage;
import pageObjects.searchCustomerPage;

import org.apache.log4j.Logger;

import java.util.Properties;

public class baseClass {
    public WebDriver driver;
    public LoginPage loginPage;
    public AddCustomerPage addCustomerPage;
    public searchCustomerPage searchCustomerPage;
    public static Logger logger;
    public Properties prop;

    public String randomString(){
        String generatedstring = RandomStringUtils.randomAlphabetic(8);
        return generatedstring;
    }
    public String randomAlpNum(){ //created for unquie email id
        String generatedstring = RandomStringUtils.randomAlphabetic(3);
        String generatedNumber = RandomStringUtils.randomNumeric(5);
        return (generatedstring);
    }
}
