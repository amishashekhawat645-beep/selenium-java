package Test;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Frame {

	public static void main(String[] args) {
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
    	driver.get("https://demo.automationtesting.in/Frames.html");
    	JavascriptExecutor js= (JavascriptExecutor) driver;``
    	js.executeScript("window.scrollBy(0,500)");
//    	first method handle by index num starting with 0 : frame driver.switchTo().frame(0);
//     2 nd method using id/name: driver.switchTo().frame("singleframe");
    	 
//     3rd method using webelement : 	WebElement wb=driver.findElement(By.xpath("/html/body/section/div[1]/div/div/div/div[2]/div[1]/iframe"));
//    	driver.switchTo().frame(wb);
    	driver.findElement(By.xpath("/html/body/section/div/div/div/input")).sendKeys("Amisha");
    	

	}

}
