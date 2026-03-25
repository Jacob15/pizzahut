package utilities;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtility {
    public static Object[][] getExcelData(String filePath,String sheetName) throws IOException{
    	FileInputStream file = new FileInputStream(filePath);
    	
    	XSSFWorkbook workbook = new XSSFWorkbook(file);
    	
    	XSSFSheet sheet = workbook.getSheet(sheetName);
    	
    	int rowCount = sheet.getPhysicalNumberOfRows();
    	
    	int colCount = sheet.getRow(0).getPhysicalNumberOfCells();
    	
    	Object[][] data = new Object[rowCount-1][colCount];
    	
    	for(int i=1;i<rowCount;i++) {
    		for(int j=0;j<colCount;j++) {
    			data[i-1][j]=sheet.getRow(i).getCell(j).toString();
    		}
    	}
    	
    	
    	workbook.close();
    	return data;
    }
    public static String getData(int row, int col) throws IOException {
    	InputStream file=ExcelUtility.class.getClassLoader().getResourceAsStream("TestData.xlsx");
    	if(file==null) {
    		throw new RuntimeException("File is not found in the folder");
    	}
    	XSSFWorkbook workbook=new XSSFWorkbook(file);
    	XSSFSheet sheet=workbook.getSheet("Sheet1");
    	XSSFCell cell=sheet.getRow(row).getCell(col);
    	DataFormatter formatter=new DataFormatter();
    	return formatter.formatCellValue(cell);
    	}
    	
    }


