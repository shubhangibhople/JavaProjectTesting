package classprograms;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;

public class ChromeOpt {

    public static void main(String[]args) throws InterruptedException {
        ChromeOptions options=new ChromeOptions();
        //options.addArguments("start-maximized");
        //options.addArguments("incognito");
        //options.addArguments("headless");
        //options.addArguments("disable-extensions");
        //options.addArguments("version");
        Thread.sleep(3000);
       // WebDriver driver=new ChromeDriver(options);
       // driver.get("https://skpatro.github.io/demo/links/");
        Thread.sleep(3000);
        ArrayList<String>  al=new ArrayList<>();
        al.add("start-maximized");
        al.add("incognito");
        options.addArguments(al);
        WebDriver driver=new ChromeDriver(options);
        driver.get("https://skpatro.github.io/demo/links/");
        Thread.sleep(1000);
        driver.findElement(By.name("NewTab")).click();
        Thread.sleep(5000);
        Set<String> allwindowsId=driver.getWindowHandles();
        Iterator<String> it=allwindowsId.iterator();
        String mainIdPage=it.next();
        String newIdPage=it.next();
        System.out.println("main id page is:::"+driver.getTitle());
        driver.switchTo().window(newIdPage);
        Thread.sleep(5000);
        System.out.println("new id page is:::"+driver.getTitle());
        String newTabElementText = driver.findElement(By.xpath("//h3[contains(text(),'QA tools')]")).getText();
        System.out.println(newTabElementText);
        driver.switchTo().window(mainIdPage);
        String mainPageElementText = driver.findElement(By.xpath("//b[text()='[Dummy Controls]']")).getText();
        System.out.println(mainPageElementText);

        driver.quit();
    }
}
