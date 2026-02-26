package Test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Hover {

	public static void main(String args[]) {
//    	System.setProperty("webdriver.chrome.driver", "C:\\Users\\Tina\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
    	
    	WebDriver driver= new ChromeDriver();
    	driver.manage().window().maximize();
    	driver.get("https://demo.automationtesting.in/Register.html");
//      WebElement	ts=driver.findElement(By.xpath("/html/body/header/nav/div/div[2]/ul/li[4]/a"));
//      Actions ad=new Actions(driver);
//     ad.moveToElement(ts).build().perform();
//     
//     WebElement ar=driver.findElement(By.xpath("/html/body/header/nav/div/div[2]/ul/li[4]/ul/li[3]/a"));
//     Actions ag=new Actions(driver);
//     ag.moveToElement(ar).perform();
    	WebElement as=driver.findElement(By.xpath("/html/body/header/nav/div/div[2]/ul/li[6]/a"));
    	Actions ad=new Actions(driver);
    	ad.moveToElement(as).perform();
    	WebElement ts=driver.findElement(By.xpath("/html/body/header/nav/div/div[2]/ul/li[6]/ul/li[1]/a"));
    	Actions ap=new Actions(driver);
    	ap.moveToElement(ts).perform();
    	driver.findElement(By.xpath("/html/body/header/nav/div/div[2]/ul/li[6]/ul/li[1]/ul/li[1]/a")).click();
    	
    	
}
}