package projectPack;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

import org.apache.poi.xssf.usermodel.*;

public class loginRegData {
	
	public List<String[]> RLData() throws IOException {

        List<String[]> dataList = new ArrayList<>();

        FileInputStream fis = new FileInputStream("E:\\Testing\\automation ecom proj\\regLoinData.xlsx");
        XSSFWorkbook w = new XSSFWorkbook(fis);
        XSSFSheet s = w.getSheet("people_50");

        int lastRow = s.getLastRowNum();

        for(int i = 1; i <= lastRow; i++) {
            XSSFRow row = s.getRow(i);
            if(row != null) {
                String[] data = new String[5];

                data[0] = row.getCell(0).getStringCellValue(); // firstName
                data[1] = row.getCell(1).getStringCellValue(); // lastName
                data[2] = row.getCell(2).getStringCellValue(); // email
                data[3] = row.getCell(3).getStringCellValue(); // password
                data[4] = row.getCell(4).getStringCellValue(); // confirm

                dataList.add(data);
            }
        }

        fis.close();
        w.close();
        return dataList;
    }
	
}
