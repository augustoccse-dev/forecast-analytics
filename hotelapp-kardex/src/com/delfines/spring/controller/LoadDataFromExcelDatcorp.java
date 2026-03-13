package com.delfines.spring.controller;

import java.io.File;
import java.io.IOException;
import java.util.Iterator;

import org.apache.poi.openxml4j.exceptions.InvalidFormatException;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

import com.delfines.business.InventarioDatcorpBo;

public class LoadDataFromExcelDatcorp {

	private File file;
	
	public static void main(String[] args) throws IOException, InvalidFormatException {
		// TODO Auto-generated method stub
		//LoadDataFromExcelDatcorp d=new LoadDataFromExcelDatcorp();
		//d.insertData();
	}
	
	public LoadDataFromExcelDatcorp(File archivo){
		this.file=archivo;
	}
	
	public void insertData(String fechaInv,String denominacionInv,String almacenInv) throws IOException, InvalidFormatException{
		// TODO Auto-generated method stub
        Workbook workbook = WorkbookFactory.create(this.file);
        InventarioDatcorpBo datcorp=new InventarioDatcorpBo();
        
        datcorp.eliminarRegistros();
        
        if(workbook!=null){
        	Sheet sheet = workbook.getSheetAt(0);
        	if(sheet!=null){
        		Iterator<Row> rowIterator = sheet.rowIterator();
        		Integer orden=0;
                while (rowIterator.hasNext()) {
                    Row row = rowIterator.next();
                    if(row!=null){
                    	String codigo=row.getCell(0)!=null?row.getCell(0).getStringCellValue():"";
                        if(codigo.trim().equals("Cod. Articulo")||
                        		codigo.trim().equals("Usuario:")){
                        	;
                        }else{
                        	String denominacion=row.getCell(1)!=null?row.getCell(1).getStringCellValue():"";
                            String unidad=row.getCell(2)!=null?row.getCell(2).getStringCellValue():"";
                        	datcorp.insertarRegistros(++orden, "15/12/2019", codigo, denominacion, unidad);
                        }
                    }
                }
                datcorp.actualizaRegistros(fechaInv,denominacionInv,almacenInv);
                // Closing the workbook
                workbook.close();
        	}
        }
        
	}

}
