package com.delfines.spring.controller;

import com.delfines.business.ClienteBo;
import com.delfines.business.ServicioBatchBo;
import com.delfines.vo.TipoCambioDia;
import com.delfines.vo.Usuario;

public class CreateOpera2DBFConcar {
	
	public static void main(String[] args) {
    	try{
    		System.out.println("INICIA CREA BDF OPERA - CONCAR");
    		
    		ClienteBo bo=new ClienteBo();
        	//String fechaComp=bo.getDate();
    		String fechaComp="21/03/2021";
        	
        	CreateOpera2DBFConcar concar=new CreateOpera2DBFConcar();
		    concar.create(fechaComp);
		    
		    System.out.println("FINALIZA CREA BDF OPERA - CONCAR");
    	}catch(Exception e){
    		e.printStackTrace();
    	}
    }
	
	public void create(String fechaComp){
		try{
			JavaOpera2DBFWrite dbfWrite=new JavaOpera2DBFWrite(fechaComp);
			Integer cantidad=dbfWrite.createDBFConcar(fechaComp);
		}catch(Exception e){
			e.printStackTrace();
	    }
	}
	
}