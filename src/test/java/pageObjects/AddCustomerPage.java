package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.By.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public class AddCustomerPage {
  WebDriver driver;
    public AddCustomerPage(WebDriver driver) {

        this.driver=driver;
        PageFactory.initElements(driver ,this);
    }

   By customersIcon = By.xpath("//a[@href='#']//p[contains(text(),'Customers')]");
   By Customers = By.xpath("/html/body/div[3]/aside/div/nav/ul/li[4]/ul/li[1]/a");
   By addNew = By.xpath("//a[@class='btn btn-primary']");
   By mail = By.xpath("//input[@id='Email']");
   By pswd = By.xpath("//input[@id='Password']");
   By Firstname = By.xpath("//input[@id='FirstName']");
   By Lastname = By.xpath("//input[@id='LastName']");
   By rMaleGender = By.xpath("//input[@id='Gender_Male']");
   By rFemaleGender = By.xpath("//input[@id='Gender_Female']");
   By Company = By.xpath("//input[@id='Company']");
   //By  VatId = By.xpath("//input[@id='customer_attribute_1']");
   By tax = By.xpath("//input[@id='IsTaxExempt']");
   By adminCmt = By.xpath("//textarea[@id='AdminComment']");
   By buttonSave = By.xpath("//button[@name='save']");

public void customTab(){
    driver.findElement(customersIcon).click();
}
public void customerPage(){
    driver.findElement(Customers).click();
}
public void addNew(){
    driver.findElement(addNew).click();
}
public String getPageTitle(){
    return driver.getTitle();
}
public void setMail(String email){
    driver.findElement(mail).sendKeys(email);
}

public void setPassword(String password){
    driver.findElement(pswd).sendKeys(password);
}

public void setFirstname(String firstname){
    driver.findElement(Firstname).sendKeys(firstname);
}

public void setLastname(String lastname){
    driver.findElement(Lastname).sendKeys(lastname);
}

public void setGender(String gender){
    if(gender.equals("Male")){
        driver.findElement(rMaleGender).click();
    }
    else if(gender.equals("Female")){
        driver.findElement(rFemaleGender).click();
    }
}

public void setCompany(String company){
    driver.findElement(Company).sendKeys(company);
}

//public void setVatId(String vatId){
    //driver.findElement(VatId).sendKeys(vatId);
//}

public void setTax(){
    driver.findElement(tax).click();
}

public void setAdminCmt(String comment){
    driver.findElement(adminCmt).sendKeys(comment);
}

public void saveButton(){
    driver.findElement(buttonSave).click();
}
}
