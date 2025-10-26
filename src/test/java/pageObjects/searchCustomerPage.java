package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utilities.WaitHelper;

import java.util.List;
import java.util.NoSuchElementException;

public class searchCustomerPage {
    WebDriver driver;
    WaitHelper helper;



    public searchCustomerPage(WebDriver driver) {
        this.driver=driver;
        PageFactory.initElements(driver, this);
         helper = new WaitHelper(driver);
    }


    @FindBy(xpath = "/html/body/div[3]/aside/div/nav/ul/li[4]/ul/li[1]/a")
    public WebElement customLink;

    public void link(){
        customLink.click();
    }

    @FindBy(xpath = "//div[@class='search-text']")public WebElement searchField;

    public void searchField(){
        searchField.click();
    }

    @FindBy(xpath = "//input[@id='SearchEmail']")
    public WebElement Email;

    public void setEmail(String email) {
        helper.WaitForElement(Email,30);
        Email.clear();
        Email.sendKeys(email);
    }

    @FindBy(xpath = "//input[@id='SearchFirstName']")
    public WebElement FirstName;

    public void getFirstName(String firstName) {
        helper.WaitForElement(FirstName,30);
        FirstName.clear();
        FirstName.sendKeys(firstName);
    }

    @FindBy(xpath = "//input[@id='SearchLastName']")
    public WebElement LastName;

    public void getLastName(String lastName) {
        helper.WaitForElement(LastName,30);
        LastName.clear();
        LastName.sendKeys(lastName);
    }

    @FindBy(xpath = "//button[@id='search-customers']")
    public WebElement SearchButton;

    public void Button() {
        helper.WaitForElement(SearchButton,30);
        SearchButton.click();
    }

    @FindBy(xpath = "//div[@id='customers-grid_wrapper']//tbody/tr")
    List<WebElement> tableRows;

    public int getCustomerList() {
        return (tableRows.size());

    }

    @FindBy(xpath = "//div[@id='customers-grid_wrapper']")
    public WebElement table;

    @FindBy(xpath = "//div[@id='customers-grid_wrapper']//tbody/tr/td")
    List<WebElement> tableCells;

    public int getCustomerCells() {
        return (tableCells.size());
    }

    public boolean searchCustomerByEmail(String email) {
        boolean flag = false;

        for (WebElement row : tableRows) {
            try {
                WebElement emailCell = row.findElement(By.xpath("./td[2]"));
                String actualEmail = emailCell.getText().trim();
                System.out.println("Found: " + actualEmail);

                if (actualEmail.equalsIgnoreCase(email.trim())) {
                    flag = true;
                    break;
                }
            } catch (NoSuchElementException e) {
                System.out.println("Email cell not found in row, skipping...");
            }
        }

        return flag;
    }



}
