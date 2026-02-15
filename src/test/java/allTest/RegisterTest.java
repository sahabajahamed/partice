package allTest;

import org.testng.annotations.Test;

import com.pages.LandingPage;
import com.pages.RegisterPage;

import baseTest.BaseTest;

public class RegisterTest extends BaseTest {


    @Test
    public  void verifyuserCanfromfill()
    {
        LandingPage landingpage=new LandingPage(page);
        landingpage.clickRegister();
        RegisterPage register=new RegisterPage(page);
        register.fillupform(generateRandomUsername(), generateRandomFirstName(), generateRandomLastName());
        
    }
    
}
