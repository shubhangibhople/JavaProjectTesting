package classprograms;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebDriverMethod {

    public static void main(String[]args) throws InterruptedException{

        WebDriver driver =new ChromeDriver();

        driver.get("https://in.linkedin.com/");
        Thread.sleep(3000);
       // driver.close();
       // driver.manage().window().maximize();
       // Thread.sleep(3000);
        //driver.manage().window().minimize();
       // Thread.sleep(3000);
        //driver.navigate().to("http://www.google.com");
        //Thread.sleep(3000);
        //driver.navigate().back();
       // Thread.sleep(3000);
        //driver.navigate().forward();
       // Thread.sleep(3000);
       // driver.navigate().refresh();
        String title= driver.getTitle();
        System.out.println("enter the title of the webpage:"     + title);

        String url= driver.getCurrentUrl();
        System.out.println("enter current url of the webpage"  + url);
    }
}
