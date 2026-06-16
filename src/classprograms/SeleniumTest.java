package classprograms;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import java.util.Scanner;

public class SeleniumTest {
        static WebDriver driver;
    public static void main(String[]args) throws InterruptedException{

        Scanner sc= new Scanner(System.in);

        System.out.println("enter the browser name which you want:");

        String browserName=sc.next();

        if(browserName.equals("chrome")){
            driver=new ChromeDriver();
        }else if(browserName.equals("firefox")){
            driver=new FirefoxDriver();
        }else if(browserName.equals("edge")){
            driver=new EdgeDriver();
        }
        driver.get("http://www.google.com");
        Thread.sleep(1000);


    }
}
