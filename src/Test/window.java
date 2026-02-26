package Test;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class window {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.get("https://demo.automationtesting.in/Windows.html");
		driver.manage().window().maximize();
		driver.findElement(By.xpath("/html/body/div[1]/div/div/div/div[2]/div[1]/a/button")).click();

		String mainwindow = driver.getWindowHandle();
		Set<String> allwindow = driver.getWindowHandles();
//        Iterator it= allwindow.iterator();
//        while(it.hasNext()) {
//        	if(!(it.next().equals(mainwindow))) {
//        		driver.switchTo().window((String)it.next());
//        		break;
//        	}

		for (String window : allwindow) {
			if (!window.equals(mainwindow)) {
				driver.switchTo().window(window);
				break;
			}
		}
		System.out.println("Title of new window:" + driver.getTitle());
		Thread.sleep(3000);

		driver.close();
		driver.switchTo().window(mainwindow);
		System.out.println("Back to main window:" + driver.getTitle());
		
		driver.quit();

	}

}
