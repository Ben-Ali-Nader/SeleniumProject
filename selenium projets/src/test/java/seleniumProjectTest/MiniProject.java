package seleniumProjectTest;

import java.time.Duration;

import javax.swing.text.html.Option;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class MiniProject {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.navigate().to("https://www.google.fr/");
		 driver.findElement(By.xpath("//*[@role='none' and contains(text(),'Tout accepter')]")).click();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.findElement(By.xpath("//*[@target='_top']")).click();
		driver.findElement(By.xpath("//*[@id=\"yDmH0d\"]/c-wiz/div/div[3]/div/div[2]/div/div/div[1]/div/button/span")).click();
		driver.findElement(By.xpath("//*[@jsname='K4r5Ff' and contains(text(),'Pour mon usage personnel' )]")).click();
		
		driver.findElement(By.xpath("//*[@id='firstName' ]")).sendKeys("Alltest");
		driver.findElement(By.xpath("//*[@id='lastName' ]")).sendKeys("Consulting");
		
		driver.findElement(By.xpath("//*[@type='button' ]")).click();
		
		driver.findElement(By.xpath("//*[@id='day']")).sendKeys("31");
		driver.findElement(By.xpath("//*[@id='year']")).sendKeys("1991");
		
		Thread.sleep(1000);
		
		
		WebElement opt = driver.findElement(By.xpath("//*[@id='month']"));
		Select option = new Select(opt);
		option.selectByIndex(8);
		
		Thread.sleep(1000);
		
		WebElement opt1 = driver.findElement(By.xpath("//*[@id='gender' ]"));
		Select option1 = new Select(opt1);
		option1.selectByIndex(2);
		
		
		driver.findElement(By.xpath("//*[@target='_blank' ]")).click();
		Thread.sleep(1500);
		
		String retour = driver.getWindowHandle();
		driver.switchTo().window(retour);
		
		driver.findElement(By.xpath("//*[@type='button' ]")).click();
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@class='jOkGjb' ]"))).click();
		
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@type='button']"))).click();
		
	
		 driver.findElement(By.xpath("//*[@name='Passwd']")).sendKeys("123456789nader@");
		 driver.findElement(By.xpath("//*[@name='PasswdAgain']")).sendKeys("123456789nader@");
		
		 
		
		 wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@type='button']"))).click();
		
		
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id='phoneNumberId']"))).sendKeys("20977552");
		
		driver.findElement(By.xpath("//*[@type='button']")).click();
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		Thread.sleep(5000);
	    driver.quit();

	}

}
