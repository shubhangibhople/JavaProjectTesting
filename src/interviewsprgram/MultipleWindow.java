package interviewsprgram;

import org.apache.poi.hwpf.model.SectionTable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.Set;

public class MultipleWindow {

    public static void main(String[]args) throws InterruptedException {

        WebDriver driver=new ChromeDriver();
        driver.get("https://example.com");
        driver.manage().window().maximize();
        Thread.sleep(3000);
// 1. Store the current (parent) window handle
        String ParentWindow=driver.getWindowHandle();
        System.out.println("Parent Tab Title: " + driver.getTitle());

// 2. Trigger an action that opens a new window/tab
        driver.findElement(By.xpath("//a[contains(text(),'Learn more')]")).click();
        // 3. Get all available window handles
        Set<String> allhandles=driver.getWindowHandles();
        // 4. Switch to the new window (looping through handles)

        for(String al:allhandles){
            if(!al.equals(allhandles)){
                driver.switchTo().window(al);
                break;
            }
        }
        // Perform actions in the new tab
        System.out.println("New Tab Title: " + driver.getTitle());
        // 5. Close and return to the original window
        //driver.close();
        //driver.switchTo().window(ParentWindow);

        


    }
}
