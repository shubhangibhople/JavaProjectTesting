package classprograms;

import org.apache.poi.ss.usermodel.*;

import java.io.FileInputStream;
import java.io.IOException;

public class ExcelReadEg5 {
    public static void main(String[] args) throws IOException {

        FileInputStream myfile = new FileInputStream("C:\\Users\\lenovo\\Documents\\testing.xlsx");
        Workbook myworkbook = WorkbookFactory.create(myfile);
        Cell myCell;

        Sheet mysheet = myworkbook.getSheet("Sheet3");

        //access data by using for loop for row and cell
        //outer loop for row and inner loop for cell
        for (int i = 0; i <= 6; i++) {
            for (int j = 0; j <= 0; j++) {
                //inner for loop-->cell-->0-3
                String mydata = mysheet.getRow(i).getCell(j).getStringCellValue();
                System.out.println(mydata + "  ");

            }
            System.out.println();
        }
    }
}
