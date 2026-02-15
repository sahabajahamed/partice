package baseTest;


import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.github.javafaker.Faker;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class BaseTest {


    protected Playwright playwright;
    protected BrowserContext browserContext;
    protected Browser browser;
    protected Page page;
    protected Properties prop;

    public Properties initProp() throws IOException {

        FileInputStream ip =
                new FileInputStream("src/test/resources/config.properties");

        prop = new Properties();
        prop.load(ip);

        return prop;
    }
@BeforeMethod
    public void setup() throws IOException {

        prop = initProp();

    String browsername = prop.getProperty("browser");
    String url = prop.getProperty("url");

    playwright = Playwright.create();

        System.out.println(browsername + " Browser Name");
        System.out.println(url + " URL Name");

        playwright = Playwright.create();

        switch (browsername.toLowerCase()) {

            case "chromium":
                browser = playwright.chromium()
                        .launch(new BrowserType.LaunchOptions().setHeadless(false));
                break;

            case "firefox":
                browser = playwright.firefox()
                        .launch(new BrowserType.LaunchOptions().setHeadless(false));
                break;

            case "webkit":
                browser = playwright.webkit()
                        .launch(new BrowserType.LaunchOptions().setHeadless(false));
                break;

            case "chrome":
                browser = playwright.chromium()
                        .launch(new BrowserType.LaunchOptions()
                                .setChannel("chrome")
                                .setHeadless(false));
                break;

            default:
                throw new RuntimeException("Browser not supported: " + browsername);
        }

        browserContext = browser.newContext(
                new Browser.NewContextOptions().setViewportSize(1920, 1080));

        page = browserContext.newPage(); // FIXED (removed Page keyword)

        page.navigate(url); // FIXED
    }
@AfterMethod
    public void tearDown() {

        page.close();
        browser.close();
        playwright.close();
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

