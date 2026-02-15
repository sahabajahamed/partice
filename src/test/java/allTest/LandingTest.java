package allTest;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.base.BasePage;
import com.microsoft.playwright.APIRequestContext;
import com.microsoft.playwright.APIResponse;
import com.microsoft.playwright.Playwright;
import com.pages.LandingPage;

import baseTest.BaseTest;

public class LandingTest extends BaseTest{


    @Test
    public void launchBrpwser() throws IOException, InterruptedException
    {
         BasePage basepage= new BasePage(page);
       String tittle=basepage.getPageTittle();
       Assert.assertEquals(tittle,prop.getProperty("LoginPageGetti") );
          System.out.println("Test Executed Successfully");
          LandingPage landingpage=new LandingPage(page);
          String url2=landingpage.getPageTittle();
          landingpage.clickRegister();
         Thread.sleep(4000);
      

        
    }

    @Test
    public void tocheckBrokenLink()
    {
        Playwright playwright=Playwright.create();
        APIRequestContext request=playwright.request().newContext();
       APIResponse response= request.get("https://www.opencart.com/index.php?route=account/register");
       int status =response.status();

       if(status>=400)
       {
        System.err.println("Broken Link " + status);
       }
    }
    
}
