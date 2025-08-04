package seleniumProjectTest;

import java.util.List;

import org.checkerframework.checker.units.qual.Length;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;

import com.github.dockerjava.api.model.Driver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TestElement {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver;
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--disable-search-engine-choice-screen");
		driver = new ChromeDriver(options);
		driver.manage().window().maximize();
		
		/*driver.navigate().to("https://www.google.com");
		driver.findElement(By.id("L2AGLb")).click();
		driver.manage().window().maximize();
		WebElement shearch = driver.findElement(By.name("q"));
		shearch.sendKeys("facebook",Keys.ENTER);*/
		
		driver.navigate().to("https://trytestingthis.netlify.app/");
		List<WebElement> listeDesOptions = driver.findElements(By.name("Optionwithcheck[]"));
		
	/*	 for (int i = 0; i < listeDesOptions.size(); i++) {
	           WebElement element = listeDesOptions.get(i);
	            System.out.println(element.getText());
	        } */
		
		for(WebElement element : listeDesOptions ) {
			System.out.println(element.getText());
			driver.findElement(By.cssSelector("#owc > option:nth-child(3)")).click();
			if(listeDesOptions.size()>=1) {
			
				System.out.println("loption deux est selectioné" );
			}else {
				System.out.println("erreur");
			}
		
		
		// driver.findElement(By.id("fname")).sendKeys("hello");
		
	    //	driver.findElement(By.cssSelector("#fname")).sendKeys("hello");
		
		// exemple avec javascript
		
	/*	driver.navigate().to("https://www.google.com");
		driver.findElement(By.id("L2AGLb")).click();
		JavascriptExecutor js = (JavascriptExecutor)driver;
		WebElement btn = driver.findElement(By.name("btnI"));
		js.executeScript("arguments[0].click()", btn);*/
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		Thread.sleep(4000);
		driver.quit();
		
		

	}

}
}