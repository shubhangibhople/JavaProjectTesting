package classprograms;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.Iterator;
import java.util.Set;

public class NewTabPopUp {

    public static void main(String[]args) throws InterruptedException {

        WebDriver driver=new ChromeDriver();
        driver.get("https://skpatro.github.io/demo/links");
        driver.manage().window().maximize();
        Thread.sleep(300);

        driver.findElement(By.name("NewTab")).click();
        Thread.sleep(5000);

        Set<String> allwindowId= driver.getWindowHandles();
        Iterator<String> it=allwindowId.iterator();
        String mainWindowId=it.next();
        String newTab=it.next();
        System.out.println("print main page title ===="+driver.getTitle());
        Thread.sleep(5000);
        driver.switchTo().window(newTab);
        System.out.println("print newtab page title ===="+driver.getTitle());

        String NewTabElement =driver.findElement(By.xpath("//h3[contains(text(),'QA tools &')]")).getText();
        System.out.println(NewTabElement);

        driver.switchTo().window(mainWindowId);
        String MainTabElement=driver.findElement(By.xpath("//b[contains(text(),'[Dummy Controls]')]")).getText();
        System.out.println(MainTabElement);



    }
}
