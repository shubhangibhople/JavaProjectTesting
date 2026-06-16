package classprograms;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

import java.io.File;
import java.io.IOException;


public class ScreenShotEg1 {

    public static void main(String[]args) throws InterruptedException, IOException {
        int a=10;
        byte b=(byte)a;
        WebDriver driver=new ChromeDriver();
        driver.get("https://www.vctcpune.com/");
        driver.manage().window().maximize();
        Thread.sleep(3000);

       File source=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
       System.out.println(source);
       File destination=new File("D:\\practice\\test.png");
        FileHandler.copy(source,destination);
        driver.quit();
    }
}
