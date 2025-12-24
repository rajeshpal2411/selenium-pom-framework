// src/main/java/pages/LoginPage.java
package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
    WebDriver driver;
    public LoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }
    // Locators
    @FindBy(id = "fname")
    private WebElement firstNameField;



    public void setFirstNameField(String value) {
        firstNameField.clear();
        firstNameField.sendKeys(value);
    }


}