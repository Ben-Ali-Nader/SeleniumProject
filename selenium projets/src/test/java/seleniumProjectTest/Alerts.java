package seleniumProjectTest;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Alerts {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriverManager.chromedriver().setup();
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--disable-search-engine-choice-screen");
		WebDriver driver = new ChromeDriver(options);
		driver.manage().window().maximize();
	
		
		driver.navigate().to("https://the-internet.herokuapp.com/javascript_alerts");
		
		//js alerts
		
		driver.findElement(By.xpath("//button[@onclick='jsAlert()']")).click();
		Thread.sleep(4000);
	    Alert alert = driver.switchTo().alert();
	    System.out.println(alert.getText());
	    alert.accept();
	    if (driver.getPageSource().contains("You successfully clicked an alert")) {
	    	
	    	System.out.println("le message de reussire est affiché");
	    }
	    
	    
	    //js confirme
	    
		driver.findElement(By.xpath("//button[@onclick='jsConfirm()']")).click();
		Thread.sleep(4000);
	    Alert alert1 = driver.switchTo().alert();
	    
	    alert1.dismiss();
	    
        if (driver.getPageSource().contains("You clicked: Cancel")) {
	    	
	    	System.out.println("le message d'annulation est affiché");
	    }
		
		//js prompt
        
        driver.findElement(By.xpath("//button[@onclick='jsPrompt()']")).click();
		Thread.sleep(4000);
	    Alert alert2 = driver.switchTo().alert();
	    alert2.sendKeys("hello test");
	    Thread.sleep(4000);
	    alert2.accept();
	   
	    
        if (driver.getPageSource().contains("You entered: hello test")) {
	    	
	    	System.out.println("le message de hello test est affiché ");
	    }
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	Thread.sleep(4000);
	driver.quit();
		
		
	}

}
