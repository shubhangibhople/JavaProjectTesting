package classprograms;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

import java.io.FileInputStream;
import java.io.IOException;

public class ExcelReadEg4 {

    public static void main(String[]args) throws IOException {

        FileInputStream myfile=new FileInputStream("C:\\Users\\lenovo\\Documents\\testing.xlsx");
        Workbook myworkbook= WorkbookFactory.create(myfile);
        Sheet mysheet=myworkbook.getSheet("Sheet3");
        //access data of coloumn
        for(int i=0;i<=6;i++){
            String mydata=mysheet.getRow(i).getCell(0).getStringCellValue();
            System.out.println("my data is :::"+mydata);
        }
    }
}
