package testPackage1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;


public class DuckDuckGoSearchTest {
    WebDriver driver;
    @BeforeTest
    public void setup() {

        driver = new ChromeDriver();
    }
@Test
    public void testDuckTitle() {

    driver.navigate().to("https://duckduckgo.com/");

  String pageTitle = driver.getTitle();


    assertTrue(pageTitle.contains("DuckDuckGo"));

    driver.quit();

}

@Test
    public void testGoogleTitle() {

    driver.navigate().to("https://google.com");
    String pageTitle = driver.getTitle();
  //  Assert.assertNotNull(pageTitle);

    assertTrue(pageTitle.contains("Google"));
    driver.quit();
}
@Test
    public void testLogoDisplayed() {
    driver.navigate().to("https://duckduckgo.com/");

    WebElement logoElement;
      logoElement = driver.findElement(By.xpath("//*[@id='__next']"));
    assertTrue(logoElement.isDisplayed());
    driver.quit();
}
@Test
    public void testSearchBoxEnabled() {
    driver.navigate().to("https://duckduckgo.com/");

    WebElement searchBoxElement;
    searchBoxElement = driver.findElement(By.id("searchbox_input"));
    assertTrue(searchBoxElement.isEnabled());
       // String searchTerm = "Selenium WebDriver";
   searchBoxElement.sendKeys("Selenium WebDriver");
   searchBoxElement.submit();
    WebElement firstSearchResult;
    firstSearchResult = driver.findElement(By.xpath("(//*[@id='r1-0']/div[2]/div/div/a/div/p/span[1]"));
    String actualLink = firstSearchResult.getAttribute("href");
String expectedSearchResult = "https://www.selenium.dev/documentation/webdriver/";

    assertEquals(actualLink, expectedSearchResult, "The URL of the first search result does not match the expected link.");

}
}
