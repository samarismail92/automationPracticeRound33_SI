package testPackage1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeGroups;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;


public class DuckDuckGoSearchTest {
    WebDriver driver;
    @BeforeGroups("setup")
    public void setup() {

        driver = new ChromeDriver();
    }
@Test(groups = {"setup"})
    public void testDuckTitle() {

    driver.navigate().to("https://duckduckgo.com/");

  String pageTitle = driver.getTitle();


    Assert.assertNotNull(pageTitle);
    assertTrue(pageTitle.contains("DuckDuckGo"));

    driver.quit();

}

@Test(groups = {"setup"})
    public void testGoogleTitle() {

    driver.navigate().to("https://google.com");
    String pageTitle = driver.getTitle();
  //  Assert.assertNotNull(pageTitle);

    Assert.assertNotNull(pageTitle);
    assertTrue(pageTitle.contains("Google"));
    driver.quit();
}
@Test(groups = {"setup"})
    public void testLogoDisplayed() {
    driver.navigate().to("https://duckduckgo.com/");

    WebElement logoElement;
      logoElement = driver.findElement(By.xpath("//*[@id='__next']"));
    assertTrue(logoElement.isDisplayed());
    driver.quit();
}
@Test(groups = {"setup"})
    public void testSearchBoxEnabled() {
    driver.navigate().to("https://duckduckgo.com/");

    WebElement searchBoxElement;
    searchBoxElement = driver.findElement(By.id("searchbox_input"));
    assertTrue(searchBoxElement.isEnabled());
       // String searchTerm = "Selenium WebDriver";
   searchBoxElement.sendKeys("Selenium WebDriver");
   searchBoxElement.submit();
    WebElement firstSearchResult;


  // <a href="https://www.selenium.dev/documentation/webdriver/" rel="noopener" target="_self" class="eVNpHGjtxRBq_gLOfGDr LQNqh2U1kzYxREs65IJu" data-testid="result-title-a" data-handled-by-react="true"><span class="EKtkFWMYpwzMKOYr0GYm LQVY1Jpkk8nyJ6HBWKAk">WebDriver - Selenium</span></a>

    // tagname[@attribute='value']

// couldn't find working xpath for the first result link, tried multiple ways but no success


    firstSearchResult =driver.findElement(By.xpath("(//a[@data-testid='result-title-a'])[1]"));

    String actualLink = firstSearchResult.getAttribute("href");
String expectedSearchResult = "https://www.selenium.dev/documentation/webdriver/";

    assertEquals(actualLink, expectedSearchResult, "The URL of the first search result does not match the expected link.");

}
@Test
    public void testNavigationToMozilla() {
        driver = new FirefoxDriver();
    driver.navigate().to("https://duckduckgo.com/");
    WebElement searchBoxElement;
    searchBoxElement = driver.findElement(By.id("searchbox_input"));
    assertTrue(searchBoxElement.isEnabled());
    // String searchTerm = "Selenium WebDriver";
    searchBoxElement.sendKeys("TestNG");
    searchBoxElement.submit();

    // from here I have copied as I couldn't find or assert the xpath again
    String xpathForFourthResult = "(//div[@id='links']//div[contains(@class, 'nrn-react-div')])[4]//h2//a";

    WebElement fourthResultTitle = driver.findElement(By.xpath(xpathForFourthResult));
    String actualText = fourthResultTitle.getAttribute("href");
    String expectedText = "https://www.tutorialspoint.com/testng/index.htm";

    assertEquals(actualText, expectedText,
            "The text of the 4th search result does not match the expected title."
    );
    driver.quit();

    }

}
