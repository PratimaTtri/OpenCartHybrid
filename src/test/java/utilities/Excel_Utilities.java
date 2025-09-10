package utilities;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Excel_Utilities {
	
	public FileInputStream fis;
	public FileOutputStream fo;
	public XSSFWorkbook wb;
	public XSSFSheet sheet;
	public XSSFRow row;
	public XSSFCell cell;
	public CellStyle style;
	String path;
	
	public Excel_Utilities(String path)
	{
		this.path=path;
	}
    
	public int getRowCount(String sheetName) throws IOException
	{
		fis=new FileInputStream(path);
		wb=new XSSFWorkbook(fis);
		sheet=wb.getSheet(sheetName);
		int rowCount=sheet.getLastRowNum();
		wb.close();
		fis.close();
		return rowCount;
	}
	
	public int getCellCount(String sheetName,int rowNum ) throws IOException
	{
		fis=new FileInputStream(path);
		wb=new XSSFWorkbook(fis);
		sheet=wb.getSheet(sheetName);
		row=sheet.getRow(rowNum);
		int cellCount=row.getLastCellNum();
		wb.close();
		fis.close();
		return cellCount;
	}
	public String getCellData(String sheetName,int rowNum,int colum) throws IOException
	{
		fis=new FileInputStream(path);
		wb=new XSSFWorkbook(fis);
		sheet=wb.getSheet(sheetName);
		row=sheet.getRow(rowNum);
		cell=row.getCell(colum);
		
		DataFormatter formatter=new DataFormatter();
		String data;
		try {
		data=formatter.formatCellValue(cell);
		}
		catch(Exception e)
		{
			data=" ";
		}
		wb.close();
		fis.close();
		return data;
	}
	public void setCellData(String sheetName,int rowNum,int colum,String data) throws IOException
	{
		File xlfile=new File(path);
		if(xlfile.exists())//If file does not exists create one
		{
			wb=new XSSFWorkbook();
			fo=new FileOutputStream(path);
			wb.write(fo);
		}
		
		fis=new FileInputStream(path);
		wb=new XSSFWorkbook(fis);
		
	    if(wb.getSheetIndex(sheetName)==-1)//If sheet does not exists it will create one
        wb.createSheet(sheetName);
        sheet=wb.getSheet(sheetName);
        
        if(sheet.getRow(rowNum)==null)//if row does not exists create one
        row=sheet.createRow(rowNum);
        row=sheet.getRow(rowNum);
        
        cell=row.createCell(colum);
        cell.setCellValue(data);
        fo=new FileOutputStream(path);
        wb.write(fo);
        wb.close();
        fis.close();
        fo.close();
        
       }
	
	public void fillGreenColor(String sheetName,int rowNum,int coulm) throws IOException
	{
		fis=new FileInputStream(path);
		wb=new XSSFWorkbook(fis);
		sheet=wb.getSheet(sheetName);
		row=sheet.getRow(rowNum);
		cell=row.getCell(coulm);
		
		style=wb.createCellStyle();
		style.setFillForegroundColor(IndexedColors.GREEN.getIndex());
		
		style.setFillPattern(FillPatternType.SOLID_FOREGROUND);
		cell.setCellStyle(style);
		wb.write(fo);
        wb.close();
        fis.close();
        fo.close();
	}
	
	public void fillRedColor(String sheetName,int rowNum,int coulm) throws IOException
	{
		fis=new FileInputStream(path);
		wb=new XSSFWorkbook(fis);
		sheet=wb.getSheet(sheetName);
		row=sheet.getRow(rowNum);
		cell=row.getCell(coulm);
		
		style=wb.createCellStyle();
		style.setFillForegroundColor(IndexedColors.RED.getIndex());
		
		style.setFillPattern(FillPatternType.SOLID_FOREGROUND);
		cell.setCellStyle(style);
		wb.write(fo);
        wb.close();
        fis.close();
        fo.close();
	}
}
