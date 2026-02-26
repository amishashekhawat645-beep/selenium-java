package Test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Alert {

	
		JT
		    public static void main(String args[]) {
		    	System.setProperty("webdriver.chrome.driver", "C:\\Users\\Tina\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		    	
		    	WebDriver driver= new ChromeDriver();
		    	driver.manage().window().maximize();
		    	driver.get("https://demo.automationtesting.in/Alerts.html");
//		    	driver.findElement(By.xpath("/html/body/div[1]/div/div/div/div[2]/div[1]/button")).click();
		    	
//		    	org.openqa.selenium.Alert as=driver.switchTo().alert();
//		    	as.accept();
//		    	driver.findElement(By.xpath("/html/body/div[1]/div/div/div/div[1]/ul/li[2]/a")).click();
//		    	driver.findElement(By.xpath("/html/body/div[1]/div/div/div/div[2]/div[2]/button")).click();
//	    	    as.dismiss();
		    	
		    	driver.findElement(By.xpath("/html/body/div[1]/div/div/div/div[1]/ul/li[3]/a")).click();
		    	
		    	driver.findElement(By.xpath("/html/body/div[1]/div/div/div/div[2]/div[3]/button")).click();
		    	org.openqa.selenium.Alert as=driver.switchTo().alert();
		    	as.sendKeys("Amisha shekhawat");
		    	as.accept();
		    	
		    	
		    	}

}
