package classprograms;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class ExcelReadEg1 {

    public static void main(String[]args) throws IOException {

        //I want to read data from excel-->where is file? location-->name
        FileInputStream file=new FileInputStream("C:\\Users\\lenovo\\Documents\\testing.xlsx");
        //excel reading
      String mydata= WorkbookFactory.create(file).getSheet("Sheet1").getRow(1).getCell(0).getStringCellValue();
      System.out.println("Data from excel:::"  +mydata);
    }
}
