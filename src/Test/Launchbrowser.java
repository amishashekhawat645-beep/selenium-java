package Test;


import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;


public class Launchbrowser {
    public static void main(String args[]) {
//    	System.setProperty("webdriver.chrome.driver", "C:\\Users\\Tina\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
    	
    	WebDriver driver= new ChromeDriver();
    	driver.manage().window().maximize();
    	driver.get("https://demo.automationtesting.in/Register.html");
    	
//    	driver.findElement(By.id("firstName")).sendKeys("Amisha");
//    	driver.findElement(By.id("lastName")).sendKeys("shekhawat");
//    	driver.findElement(By.id("userEmail")).sendKeys("amisha23@gmail.com");
//    	driver.findElement(By.xpath("//textarea[@ng-model='Adress']")).sendKeys("Rajasthan");
//    	driver.findElement(By.xpath("/html/body/div[2]/div/div/div/div[2]/div[2]/form/div[3]/div[2]/div[2]/label")).click();
//    	driver.findElement(By.id("userNumber")).sendKeys("9023214738");
     	JavascriptExecutor js=(JavascriptExecutor) driver;
//    	driver.findElement(By.id("msdd")).click();
//    	driver.findElement(By.xpath("/html/body/section/div/div/div[2]/form/div[7]/div/multi-select/div[2]/ul/li[3]/a")).click();
////    
/// 
     	WebElement uploadElement=driver.findElement(By.id("imagesrc"));
     	uploadElement.sendKeys("C:\\Users\\Tina\\Desktop\\tina shekhawat\\pic.jfif");
     	
  	     js.executeScript("window.scrollBy(0,500)");
         driver.findElement(By.xpath("//span[@role='combobox']")).click();
         driver.findElement(By.xpath("/html/body/span/span/span[2]/ul/li[4]")).click();
    	
    	
    	
//    WebElement	ss=driver.findElement(By.xpath("/html/body/section/div/div/div[2]/form/div[11]/div[1]/select"));
//    Select sd=new Select(ss);
//    sd.selectByValue("1919");
//    sd.selectByVisibleText(null);
//    sd.selectByIndex(0);
    	
    }
}
