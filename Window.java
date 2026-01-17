package week5day1;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Window {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		ChromeDriver driver=new ChromeDriver();
		 driver.get("https://erail.in/");
		 driver.manage().window().maximize();
		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		 WebElement from=driver.findElement(By.id("txtStationFrom"));
		 from.clear();
		 Thread.sleep(2000);
		 from.sendKeys("MAS");
		 Thread.sleep(2000);
		 WebElement To=driver.findElement(By.id("txtStationTo"));
		 To.clear();
		 Thread.sleep(2000);
		 To.sendKeys("MDU");
		 Thread.sleep(3000);
		 driver.findElement(By.xpath("//input[@id='chkSelectDateOnly']")).click();
		 Thread.sleep(3000);
		 driver.findElement(By.xpath("//input[@id='buttonFromTo']")).click();
		 List<WebElement>list = driver.findElements(By.xpath("//table[@class='DataTable TrainList TrainListHeader stickyTrainListHeader']"));
		 for(WebElement lists:list) {
			 System.out.println(lists.getText());
		 }

}
}
