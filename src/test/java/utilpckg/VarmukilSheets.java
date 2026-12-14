package utilpckg;

import java.io.FileInputStream;

import java.io.IOException;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class VarmukilSheets {
	public static Object[][] getTestData(String path, String sheetName) throws IOException{
		FileInputStream fis =new FileInputStream(path);
		XSSFWorkbook wb=new XSSFWorkbook(fis);
		XSSFSheet sh=wb.getSheet("Sheet1");
		int rows=sh.getLastRowNum();
		int columns=sh.getRow(0).getLastCellNum();
		Object[][] data=new Object[rows][columns]; //create a 2d object array
		DataFormatter formatter=new DataFormatter();
		for(int i=1;i<=rows;i++)
		{
			for(int j=0;j<columns;j++)
			{
				data[i-1][j]=formatter.formatCellValue(sh.getRow(i).getCell(j));
			}

		}
		wb.close();
		fis.close();
		return data;
		
	}
	
}
	