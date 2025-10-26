package stepDefination;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.*;

import org.apache.log4j.PropertyConfigurator;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.chrome.ChromeDriver;
import org.junit.Assert;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import pageObjects.AddCustomerPage;
import pageObjects.LoginPage;
import pageObjects.searchCustomerPage;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.log4j.Logger;

public class steps extends baseClass{
    Thread thread;

    @Before
    public void setup() throws IOException {

        prop=new Properties();
        FileInputStream file = new FileInputStream("config.properties");
         prop.load(file);


    }
    @Before
    public void before() {
        System.out.println("before scenario start");
    }

    @After
    public void after() {
        System.out.println("after scenario start");
    }

    @After("@regression")
    public void afterScenario() {
        System.out.println("after scenario complete");
    }
    @Given("User Launch chrome browser")
    public void user_launch_chrome_browser() {

    logger = Logger.getLogger("nopCommerence");
    PropertyConfigurator.configure("Log4j.properties");


        String br = prop.getProperty("browser");
        if (br.equalsIgnoreCase("chrome")) {
            System.setProperty("webdriver.chrome.driver", "C:\\Users\\WELCOME\\IdeaProjects\\Cucumber_Demo\\Drivers\\chromedriver.exe");
            driver = new ChromeDriver();
        }
       else if (br.equalsIgnoreCase("firefox")) {
            System.setProperty("webdriver.gecko.driver", prop.getProperty("firefox"));
       driver = new FirefoxDriver();
        } else if (br.equals("ie")) {
           System.setProperty("webdriver.edge.driver", prop.getProperty("explorer"));
            driver = new EdgeDriver();
        }
        logger.info("****Launching chrome browser****");

        loginPage = new LoginPage(driver);
        addCustomerPage = new AddCustomerPage(driver);
         searchCustomerPage = new searchCustomerPage(driver);
    }

    @When("User opens URL {string}")
    public void user_opens_url(String url) {

        logger.info("****Opening url****");
        driver.manage().window().maximize();  // Maximizes the browser window
        driver.get(url);                      // Navigates to the specified URL
    }
    @When("User enters Email as {string} and Password as {string}")
    public void user_enters_email_as_and_password_as(String email, String password) {
        logger.info("****Providing Login information****");
        loginPage.email(email);
        loginPage.password(password);
    }

    @When("Click on login")
    public void click_on_login() {
        logger.info("****started login****");
        loginPage.clickLoginButton();
    }

    @Then("Page Title should be {string}")
    public void page_title_should_be(String title) {
         if(driver.getPageSource().contains("Login was unsuccessful"))
         {
             driver.quit();
             Assert.assertTrue(false);
         } else {
             Assert.assertEquals(title , driver.getTitle());
         }
    }

    @When("User click on Log out link")
    public void user_click_on_log_out_link() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.id("ajaxBusy")));
        try {
            loginPage.clickLogoutButton();
        } catch (WebDriverException e) {
            System.out.println("Retrying logout due to connection reset...");
            loginPage.clickLogoutButton(); // retry once
        }

    }

    @Then("User can view Dashboard")
    public void user_can_view_dashboard() throws InterruptedException {


        thread.sleep(1000);
        addCustomerPage.customTab();
    }

    @When("User click on customers Menu")
    public void user_click_on_customers_menu() {
        logger.info("****Adding customer****");
        addCustomerPage.customerPage();
    }

    @When("click on Add new button")
    public void click_on_add_new_button() {
      addCustomerPage.addNew();
    }

    @Then("User can view add new customer page")
    public void user_can_view_add_new_customer_page() {
     addCustomerPage.getPageTitle();
     if(addCustomerPage.getPageTitle().equals("Add a new customer / nopCommerce administration")){
         Assert.assertTrue(true);
     }else {
         Assert.assertTrue(false);
     }

    }

    @When("User enter customer info")
    public void user_enter_customer_info() {
        logger.info("****Providing customer information****");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
          addCustomerPage.setMail(randomString()+"@gmail.com");
          addCustomerPage.setPassword("test123");
          addCustomerPage.setFirstname("subash");
          addCustomerPage.setLastname("crs");
          addCustomerPage.setGender("Male");
          addCustomerPage.setCompany("Infosys");
         // addCustomerPage.setVatId("1223517");
          addCustomerPage.setTax();

          addCustomerPage.setAdminCmt("no issues");

    }

    @When("click on save button")
    public void click_on_save_button() {
        logger.info("****saving customer data****");
        addCustomerPage.saveButton();
    }

    @Then("User can view confirmation message {string}")
    public void user_can_view_confirmation_message(String string) {
        //Assert.assertTrue(driver.findElement(By.xpath("//div//button[@class=\"close\"]")).getText().contains("The new customer has added successfully"));
    }

    @Then("close browser")
    public void close_browser() {
       driver.quit();
    }

//steps for searching a customer using Email ID
@When("Click on customers Menu Item")
public void click_on_customers_menu_item() {
    searchCustomerPage.link();
}

    @When("Enter customer Email")
    public void enter_customer_email() {
        logger.info("****searching customer by email****");
        searchCustomerPage.searchField();
        searchCustomerPage.setEmail("steve_gates@nopCommerce.com");
    }
    @When("Click on search button")
    public void click_on_search_button() {
        searchCustomerPage.Button();
    }
    @Then("User should found Email in the Search table.")
    public void user_should_found_email_in_the_search_table() {
     boolean status = searchCustomerPage.searchCustomerByEmail("steve_gates@nopCommerce.com");

    Assert.assertEquals(true, status);
    }


}
