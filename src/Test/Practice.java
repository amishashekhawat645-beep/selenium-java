package Test;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Practice {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://the-internet.herokuapp.com/login");
		driver.findElement(By.id("username")).sendKeys("misha");
		driver.findElement(By.id("password")).sendKeys("1234");
		driver.findElement(By.xpath("/html/body/div[2]/div/div/form/button/i")).click();
		String a =driver.findElement(By.id("flash")).getText();
		System.out.println(a);

//		
//		JavascriptExecutor js= (JavascriptExecutor) driver;
//		js.executeScript("window.scrollBy(0,500)");
//	    
//	    driver.findElement(By.id("confirmButton")).click();
//	    org.openqa.selenium.Alert as=driver.switchTo().alert();
//	    as.accept();
//		
//		
	}

}
