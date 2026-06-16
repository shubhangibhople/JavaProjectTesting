package classprograms;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

import java.io.FileInputStream;
import java.io.IOException;

public class ExcelReadEg3 {

    public static void main(String[]args) throws IOException {

        FileInputStream myfile=new FileInputStream("C:\\Users\\lenovo\\Documents\\testing.xlsx");

        Workbook myworkbook= WorkbookFactory.create(myfile);

        Sheet mysheet=myworkbook.getSheet("Sheet2");
        //geeting row data
       for(int i=0;i<=5;i++){
           String mydata=mysheet.getRow(0).getCell(i).getStringCellValue();
           System.out.println("my sheet data is::"+mydata);

       }
    }
}
