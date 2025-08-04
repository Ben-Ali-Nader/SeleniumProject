package seleniumProjectTest;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.*;

import java.time.Duration;

public class TestNgDemo {
    WebDriver driver;
    @BeforeTest
    public void setUpTest() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--disable-search-engine-choice-screen");
        driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

    }

    @BeforeMethod
    public void googleAcces() {
        driver.navigate().to("https://www.google.com/");


    }
    @Test(priority = 1)
    public void googleTitle() {

        String title = driver.getTitle();
        System.out.println(title);
    }
    @Test(priority = 2)
    public void gmailLink() {

        boolean gmail = driver.findElement(By.xpath("//a[text()='Gmail']")).isDisplayed();
        System.out.println(gmail);
    }

    @Test(priority = 3)
    public void googleLogo() {

        boolean logo = driver.findElement(By.xpath("//img[@class='lnXdpd']")).isDisplayed();
        System.out.println(logo);
    }
   /* @Test(priority = 4)
    public void test1() {
        System.out.println("test1");
    }
    @Test(priority = 5)
    public void test2() {
        System.out.println("test2");
    }*/


   // @AfterMethod
  //  public void closeWindow() {
  //      System.out.println("close window");
  //  }
    @AfterTest
    public void msg() {
        System.out.println("Test completed");
        driver.quit();
    }
}
