package seleniumProjectTest;

import java.awt.Desktop.Action;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class MouseActions {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver;
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--disable-search-engine-choice-screen");
		driver = new ChromeDriver(options);
		driver.manage().window().maximize();
		driver.navigate().to("https://selenium08.blogspot.com/2020/01/drag-drop.html");
		
		
		/*	WebElement boxA = driver.findElement(By.xpath("//*[@id=\"sortable\"]/li[1]"));
		WebElement boxD = driver.findElement(By.xpath("//*[@id=\"sortable\"]/li[4]"));
		
		Actions action = new Actions(driver);
		action.moveToElement(boxA);
		action.clickAndHold();
		action.moveToElement(boxD);
		action.pause(Duration.ofSeconds(3));
		action.release();
		action.perform();  */
		
		
		WebElement drag = driver.findElement(By.xpath("//*[@id=\"draggable\"]"));
		WebElement drop = driver.findElement(By.xpath("//*[@id=\"droppable\"]"));
		
		
		
		Actions drags = new Actions(driver);
		drags.moveToElement(drag);
		drags.clickAndHold();
		drags.dragAndDrop(drag, drop);
		drags.build().perform();
		
		
		
		
		
		
		
		
		
		
		
		Thread.sleep(4000);
		driver.quit();
		

	}

}
