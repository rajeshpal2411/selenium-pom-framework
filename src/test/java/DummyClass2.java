import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.LoginPage;

public class DummyClass2 extends BaseTest{
    LoginPage loginPage;
    @BeforeMethod
    public void setUp(){
        loginPage= new LoginPage(driver);
    }
    @Test
    public void dummyTest1() {
        //LoginPage loginPage= new LoginPage(driver);
        System.out.println("Running DummyClass test1");
        System.out.println("Running testFirstNameField");
        loginPage.setFirstNameField("testFirstNameField");
    }
    @Test
    public void dummyTest2() {
        System.out.println("Running DummyClass test2");
        loginPage.setFirstNameField("testFirstNameField");
    }
}
