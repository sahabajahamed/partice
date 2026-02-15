package com.pages;

import com.base.BasePage;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class RegisterPage extends BasePage{

    public RegisterPage(Page page)
    {
        super(page);
    }

    //Locator 

    private final Locator USERNAME=page.getByPlaceholder("Username") ;
    private final Locator FIRST_NAME=page.getByPlaceholder("First Name");
    private final Locator LAST_NAME=page.getByPlaceholder("Last Name");
    private final Locator E_MAIL=page.getByPlaceholder("E-Mail");
    private final Locator COUNTRY_SELECT=page.locator("//select[@name='country_id']");
    private final Locator PASSWORD=page.locator("//input[@name='password'");
    private final Locator REGISTERBUTTON=page.locator("//div[@id='button-register']");


    //funcation

    public void fillupform(String username, String firstname, String lastname)
    {   page.waitForLoadState();
        USERNAME.fill(username);
        FIRST_NAME.fill(firstname);
        LAST_NAME.fill(lastname);

    }
    
    
    
    
}
