package seleniumProjectTest;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.fasterxml.jackson.databind.ser.std.StdKeySerializers.Default;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Exercice {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver ;
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--disable-search-engine-choice-screen");
		driver = new ChromeDriver(options);
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.manage().window().maximize();
		driver.navigate().to("https://www.google.com/");
		
		
		driver.findElement(By.linkText("Gmail")).click();
		driver.findElement(By.xpath("//*[@id=\"yDmH0d\"]/c-wiz/div/div[3]/div/div[2]/div/div/div[1]/div/button")).click();
		driver.findElement(By.xpath("//div[@class='dropdown__label' and contains(text(),'Créer un compte')]")).click();
		driver.findElement(By.xpath("//a[@data-action='For my personal use']")).click();
		
		driver.findElement(By.xpath("//*[@type='text' and @id='firstName']")).sendKeys("alltest");
		driver.findElement(By.xpath("//*[@type='text' and @id='lastName']")).sendKeys("consulting");
		driver.findElement(By.xpath("//*[@type='button']")).click();
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@type='tel'and @id='day']"))).sendKeys("31");
		Thread.sleep(1000);
		driver.findElement(By.xpath("//*[@type='tel'and @id='year']")).sendKeys("1991");
		Thread.sleep(1000);
		
		WebElement opt = driver.findElement(By.id("month"));
		Select option = new Select(opt);
		option.selectByIndex(8);
		
		WebElement opt1 = driver.findElement(By.id("gender"));
		Select option1 = new Select(opt1);
		option1.selectByIndex(2);
		
		
		driver.findElement(By.xpath("//*[text()='Pourquoi nous demandons la date de naissance et le genre']")).click();
		Thread.sleep(1000);
		String defaultW = driver.getWindowHandle();
		driver.switchTo().window(defaultW);
		
		
		driver.findElement(By.xpath("//*[@type='button']")).click();
		
		WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(10));
	    wait.until(ExpectedConditions.elementToBeClickable(By.id("selectionc2"))).click();
		
	    driver.findElement(By.xpath("//*[@type='button']")).click();
	    
	    
	    driver.findElement(By.xpath("//*[@name='Passwd']")).sendKeys("123456789nader@");
	    Thread.sleep(2000);
	    driver.findElement(By.xpath("//*[@name='PasswdAgain']")).sendKeys("123456789nader@");
	    
	   WebDriverWait wait2 = new WebDriverWait(driver, Duration.ofSeconds(10));
	   wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id='selectionc6']"))).click();
	    
	   
	    driver.findElement(By.xpath("//*[@type='button']")).click();
	    
	    WebDriverWait wait3 = new WebDriverWait(driver, Duration.ofSeconds(10));
	    wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@type='tel']"))).sendKeys("20977552");
	    	
	    Thread.sleep(1000);
	    driver.findElement(By.xpath("//*[@type='button']")).click();
	    
	    WebElement erreur = driver.findElement(By.xpath("//*[@class='Ekjuhf Jj6Lae']"));
	    System.out.println("message d'eurreur " + erreur.getText());
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
		
		
		Thread.sleep(5000);
	     driver.quit();
		
		
		
		
		
		
		
		

	}

}
