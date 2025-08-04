package seleniumProjectTest;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DropDown {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver;
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--disable-search-engine-choice-screen");
		driver = new ChromeDriver(options);
		driver.manage().window().maximize();
		driver.navigate().to("https://trytestingthis.netlify.app/");
		
		WebElement opt = driver.findElement(By.id("owc"));
		Select selectOption = new Select(opt);
		
		selectOption.selectByIndex(3);
		Thread.sleep(1000);
		
		selectOption.selectByIndex(2);
		Thread.sleep(1000);
		
	    List<WebElement> lisOption = selectOption.getOptions();
	    for (WebElement lis : lisOption) {
	    	System.out.println(lis.getText());
	    }
	    
		
		
		
		
		
		
		
		
		
		
        Thread.sleep(5000);
        driver.quit();
	}

}
