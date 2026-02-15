package com.base;


import com.github.javafaker.Faker;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.Page;

public class BasePage {

    public   Page page;
     protected BrowserContext context;
    
    public BasePage(Page page)
    {
        this.page=page;
         this.context = page.context(); 
    }


    public String getPageTittle()
    {
        String tittle =page.title();
        return tittle;
    }

    public String getPageUrl()
    {
        String url=page.url();
        return url;

    }

    public String getText(String selector)
    {
            String text=page.textContent(selector);
            return text;
    }
    public boolean  isElmenetVisiable(String selector)
    {
       boolean isvisbale= page.isVisible(selector);
       return isvisbale;
    }


  Faker faker=new Faker();

  public String generateRandomUsername()
  {
    return faker.name().username();

  }
  public String generateRandomFirstName()
  {
    return faker.name().firstName();
  }
  public String generateRandomLastName()
  {
    return faker.name().lastName();

  }
 
  
  
  
}
