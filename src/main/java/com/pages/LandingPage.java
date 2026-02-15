package com.pages;



import com.base.BasePage;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class LandingPage extends BasePage {

   
    private Locator REGISTER = page.locator("//a[text()='Register' and@class='btn btn-black navbar-btn']");


    public LandingPage(Page page)
    {
        super(page);
    }

    public void clickRegister()
    {
        REGISTER.click();
    }
}
    

    
    
    

