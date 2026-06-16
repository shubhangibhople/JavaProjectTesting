package classprograms;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragAndDropStudy {

    public static void main(String[] args)throws InterruptedException{

        WebDriver driver=new ChromeDriver();
        driver.get("https://demo.guru99.com/test/drag_drop.html");
        driver.manage().window().maximize();
        Thread.sleep(3000);

        WebElement source=driver.findElement(By.xpath("(//a[contains(text(),' 5000')])[1]"));
        WebElement destination=driver.findElement((By.xpath("//ol[@id='amt8']")));

        Actions actions=new Actions(driver);
        Thread.sleep(3000);
        actions.clickAndHold(source).moveToElement(destination).release().build().perform();

    }
}
