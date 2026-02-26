package Test;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragDrop {

	public static void main(String args[]) {
    	System.setProperty("webdriver.chrome.driver", "C:\\Users\\Tina\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
    	
    	WebDriver driver= new ChromeDriver();
    	driver.manage().window().maximize();
    	driver.get("https://demo.automationtesting.in/Static.html");
      
    	JavascriptExecutor js=(JavascriptExecutor) driver;
  	    js.executeScript("window.scrollBy(0,500)");
     
  	  WebElement as=driver.findElement(By.xpath("/html/body/section/div[1]/div/div[1]/div[1]/img"));
      WebElement ts=driver.findElement(By.xpath("/html/body/section/div[1]/div/div[2]/div"));
     
        Actions ap=new Actions(driver);
        ap.dragAndDrop(as, ts).perform();
     
       WebElement at=driver.findElement(By.id("mongo"));
       WebElement pd=driver.findElement(By.id("droparea"));
       ap.dragAndDrop(at, pd).perform();
       
       WebElement hr=driver.findElement(By.id("node"));
       WebElement dd=driver.findElement(By.id("droparea"));
       ap.dragAndDrop(hr, dd).perform();
       
       
	}
}
