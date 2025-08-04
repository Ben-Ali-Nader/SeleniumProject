package seleniumProjectTest;
import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Point;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.devtools.v125.profiler.model.PositionTickInfo;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Test1 {

	public static void main(String[] args) throws InterruptedException, IOException {
		// TODO Auto-generated method stub

		
	   // WebDriverManager.chromedriver().setup();
		//WebDriver driver = new ChromeDriver();
		//WebDriver driver = new EdgeDriver();
	/*	driver.get("https://www.google.com");
		driver.navigate().to("https://automationstepbystep.com/");
		System.out.println(driver.getCurrentUrl());
		System.out.println(driver.getTitle());
		Thread.sleep(200);
		
	/*	driver.navigate().back();
		Thread.sleep(200);
		driver.navigate().forward();
		Thread.sleep(200);
		driver.navigate().refresh(); */
		
	/*	String originalWindow = driver.getWindowHandle();
		driver.switchTo().newWindow(WindowType.TAB);
		Thread.sleep(200);
		driver.switchTo().newWindow(WindowType.WINDOW);
		Thread.sleep(200);
		driver.switchTo().window(originalWindow);
		
		
		Dimension size = driver.manage().window().getSize();
		System.out.println(size);
		
		System.out.println(size.height);
		System.out.println(size.width);
		
		driver.manage().window().setSize(new Dimension(900, 500));
		Thread.sleep(300);
		
		Point position = driver.manage().window().getPosition();
		System.out.println(position);
		
		driver.manage().window().setPosition(new Point(300, 300));
		Thread.sleep(300);
		
		driver.manage().window().maximize();
		Thread.sleep(300);

		driver.manage().window().minimize();
		Thread.sleep(300);

		driver.manage().window().fullscreen();
		Thread.sleep(300);
		
		File screenShot = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(screenShot, new File("./image.png"));
		*/
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new EdgeDriver();
		driver.navigate().to("https://www.google.com/");
		driver.findElement(By.id("L2AGLb")).click();
		WebElement element = driver.findElement(By.cssSelector(".lnXdpd"));
		System.out.println(element);
		File screenShot = element.getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(screenShot, new File("./image2.png"));
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		Thread.sleep(4000);
		driver.quit();
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		//Thread.sleep(600);
		//driver.close();
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	 //  WebDriverManager.edgedriver().setup();
	 //  WebDriver driver = new EdgeDriver ();
	 //  driver.navigate().to("https://www.facebook.com"); 
		
		
	 /* driver.findElement(By.xpath("//*[@id=\"facebook\"]/body/div[3]/div[2]/div/div/div/div/div[3]/div[2]/div/div[2]/div[1]/div/div[1]/div/span/span")).click();
		driver.findElement(By.xpath("//*[@id=\"email\"]")).sendKeys("20977552");
		driver.findElement(By.xpath("/html/body/div[1]/div[1]/div[1]/div/div/div/div[2]/div/div[1]/form/div[3]/a")).click();
		driver.findElement(By.xpath("//*[@id=\"identify_yourself_flow\"]/div/div[3]/div/div[1]/a")).click();
		driver.findElement(By.xpath("//*[@id=\"login_link\"]/div[3]/a")).click();
		driver.findElement(By.xpath("//*[@id=\"day\"]")).click(); */
		
        

		
		
		
	}

}
