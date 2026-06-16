package classprograms;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Date;

public class TimeStampScreenShotProg
{
    public static void main(String[]args) throws InterruptedException, IOException {

        WebDriver driver=new ChromeDriver();
        driver.get("https://www.vctcpune.com/");
        driver.manage().window().maximize();
        Thread.sleep(3000);

        String timeStamp=new SimpleDateFormat("yyyy_MM_dd_HH_mm_ss").format(new Date());

        TakesScreenshot screenshot=((TakesScreenshot) driver);
         File Source=  screenshot.getScreenshotAs(OutputType.FILE);
         File destination=new File("D:\\practice\\test1"+timeStamp+".png");
         System.out.println("your screenshot save at destination"+destination);
        FileHandler.copy(Source,destination);
        driver.quit();
}
}