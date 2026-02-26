package Test;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Manamhover {

	public static void main(String[] args) {
	WebDriver  driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://webflow.com/made-in-webflow/mouse-hover");	
	JavascriptExecutor js= (JavascriptExecutor) driver;
	 js.executeScript("window.scrollBy(0,500)");
	 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	 WebElement hv=driver.findElement(By.xpath("/html/body/div[1]/div/div/main/div[1]/div[2]/div[2]/div[1]/div[2]/div[2]/a/div[2]/div[2]/div"));
	 Actions ad=new Actions(driver);
	 ad.moveToElement(hv).perform();
	
	}

}
