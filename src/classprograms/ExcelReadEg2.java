package classprograms;

import org.apache.poi.ss.usermodel.*;

import java.io.FileInputStream;
import java.io.IOException;

public class ExcelReadEg2 {

    public static void main(String[]args) throws IOException {
        //I want to read data from excel-->where is file? location-->name
        FileInputStream myfile=new FileInputStream("C:\\Users\\lenovo\\Documents\\testing.xlsx");

        Workbook myworkbook=WorkbookFactory.create(myfile);

        Sheet mysheet=myworkbook.getSheet("Sheet1");
        Row  myrow=mysheet.getRow(1);
        Cell mycell=myrow.getCell(0);
        CellType mycelltype=mycell.getCellType();
        System.out.println("what is datatype of cell::::"+mycelltype);

        String myData = mycell.getStringCellValue();
       System.out.println(myData);

    }
}
