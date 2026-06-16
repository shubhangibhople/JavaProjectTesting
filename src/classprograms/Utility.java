package classprograms;

import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Properties;

public class Utility {

    //common method to read data from properties file
    public static String readDataFromPropertiesFile(String key) throws IOException {
        FileInputStream myfile = new FileInputStream("C:\\Users\\lenovo\\IdeaProjects\\Automation\\application.properties");
        Properties properties = new Properties();
        properties.load(myfile);
        System.out.println("read data from excel file  " + key);
        String value=properties.getProperty(key);
        return value;

    }
    public static String readDataFromExcel(int row ,int cell) throws IOException{

        FileInputStream myfile1=new FileInputStream("C:\\Users\\lenovo\\Documents\\testing.xlsx");
        String data= WorkbookFactory.create(myfile1).getSheet("Sheet4").getRow(row).getCell(cell).getStringCellValue();
        System.out.println("reading data from excel "+row+"  "+cell);
        return data;
    }
    public static  void TakeScreenshotMethod(WebDriver driver,String fileName) throws IOException{
        String timestamp=new SimpleDateFormat("yyyy_MM_dd_HH_mm_ss").format(new Date());
        File src=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
        File des=new File("C:\\Users\\lenovo\\IdeaProjects\\Automation\\src\\screenshot"+fileName  +timestamp+".png");
        System.out.println("screenshot save as the "+des);
        FileHandler.copy(src,des);
    }
}
