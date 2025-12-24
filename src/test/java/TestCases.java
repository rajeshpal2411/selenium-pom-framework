import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.LoginPage;

public class TestCases extends BaseTest {
    LoginPage loginPage;

    @BeforeMethod
    public void setUpPage() {
        loginPage = new LoginPage(driver);
    }
    @Test
    public void testFirstNameField() throws InterruptedException {
       //loginPage= new LoginPage(driver);
        System.out.println("Running testFirstNameField");
        loginPage.setFirstNameField("testFirstNameField");
        Thread.sleep(1000); // Wait for 5 seconds to see the result
       }

    @Test
    public void testFirstNameField1() throws InterruptedException {
       //loginPage= new LoginPage(driver);
        System.out.println("Running testFirstNameField");
        loginPage.setFirstNameField("testFirstNameField");
        Thread.sleep(1000); // Wait for 5 seconds to see the result
    }


}