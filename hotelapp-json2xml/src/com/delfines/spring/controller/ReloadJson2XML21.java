package com.delfines.spring.controller;

import java.io.File;
import java.io.FileFilter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.FileTime;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.concurrent.TimeUnit;

import org.apache.commons.io.filefilter.AgeFileFilter;

import com.fasterxml.jackson.core.JsonFactory;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;

public class ReloadJson2XML21 {
	
	private String serie;
	private String numero;
	private String result;
	
	public static void main(String[] args) {
		String fecha="01/09/2019";
		Integer nserie=31;
		String serie="F031";
		String numero="2893";
		
		try{
			String _PATH_SOURCE="";
			String _PATH_TARGET="";
			if(nserie==31){
				_PATH_SOURCE="\\\\10.0.0.127\\outXML\\json\\31\\";
				_PATH_TARGET="\\\\10.0.0.227\\Cmds\\";
			}else if(nserie==33){
				_PATH_SOURCE="\\\\10.0.0.127\\outXML\\json\\33\\";
				_PATH_TARGET="\\\\10.0.0.205\\Cmds\\";
			}else if(nserie==36){
				_PATH_SOURCE="\\\\10.0.0.127\\outXML\\json\\36\\";
				_PATH_TARGET="\\\\10.0.0.206\\Cmds\\";
			}else if(nserie==43){
				_PATH_SOURCE="\\\\10.0.0.127\\outXML\\json\\43\\";
				_PATH_TARGET="\\\\10.0.0.208\\Cmds\\";
			}
			
			File directory = new File(_PATH_SOURCE);
			File target = new File(_PATH_TARGET);
	
			Date sdf=new SimpleDateFormat("dd/MM/yyyy").parse(fecha);
			
			ReloadJson2XML21 r=new ReloadJson2XML21(serie,numero);
			String origen=r.displayFiles(directory,target, new AgeFileFilter(sdf,false));
			
			if(origen!=null&&origen.trim().length()>0){
				StringBuffer sb=new StringBuffer();
				sb.append(directory.getAbsolutePath()).append("\\").append(origen);
				
				StringBuffer ds=new StringBuffer();
            	ds.append(target.getAbsolutePath()).append("\\").append(origen);
    			
            	r.copyFile(new File(sb.toString()),new File(ds.toString()));	
			}
			
			System.out.println("terminated!");
		}catch(Exception e){
			e.printStackTrace();
		}
		
    }
	
	public ReloadJson2XML21(String serie,String numero){
		this.serie=serie;
		this.numero=numero;
	}
	
	public String displayFiles(File directory,File target,FileFilter fileFilter) {
		Boolean existe=Boolean.FALSE;
		String origen=null; 
		
		File[] files = directory.listFiles(fileFilter);
		for (File file : files) {
			if(!existe){
				if(file.isFile()&&file.getName().toLowerCase().endsWith(".json")){
					existe=json(directory,target,file.getName());
					if(existe){
						origen=file.getName();	
					}
				}
			}
		}
		return origen;
	}
	
	public Boolean json(File directory,File target,String file){
		Boolean existe=Boolean.FALSE;
		try {
			Integer result=0;
			StringBuffer sb=new StringBuffer();
			sb.append(directory.getAbsolutePath()).append("\\").append(file);
			
            JsonFactory factory = new JsonFactory();
            JsonParser parser = factory.createParser(new File(sb.toString()));
            
            while (parser.nextToken() != JsonToken.END_ARRAY) {
                String token = parser.getCurrentName();
                if ("Numero".equals(token)) {
                    parser.nextToken();
                    String fname = parser.getText();
                    if(fname.equals(this.numero)){
                    	result++;
                    }
                }
                if ("Serie".equals(token)) {
                    parser.nextToken();
                    String fname = parser.getText();
                    if(fname.equals(this.serie)){
                    	result++;
                    }
                }
            }
            
            if(result==2){
            	existe=Boolean.TRUE;
            }
            
        } catch (IOException e) {
        	e.printStackTrace();
            existe=Boolean.FALSE;
        }
		return existe;
	}
	
	public void copyFile(File src, File dest) throws IOException {
		Calendar cal = Calendar.getInstance();
		FileTime fileTime = FileTime.from(cal.getTimeInMillis(),TimeUnit.MILLISECONDS);
		java.nio.file.Files.setLastModifiedTime(src.toPath(), fileTime);
		Files.copy(src.toPath(), dest.toPath(),StandardCopyOption.REPLACE_EXISTING);
		//Files.copy(src.toPath(),(new File("\\\\10.0.0.227\\dir\\hola.txt")).toPath(),StandardCopyOption.REPLACE_EXISTING);
	    setResult("GENERACION DEL ARCHIVO "+dest.toPath());
	}
	
	
	public String getResult() {
		return result;
	}

	public void setResult(String result) {
		this.result = result;
	}
}

