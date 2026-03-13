package com.delfines.spring.controller;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

import com.delfines.business.MicrosInvoiceBo;
import com.delfines.business.Util;
import com.delfines.vo.MicrosCheck;

public class SendConcarUpdate {
	
	private String folderName;
	
	///\\10.0.0.17\c$\Program Files\Materials Control\etc.dll 1469117234000 131584
	
	public static void main(String[] args) {
    	try{
    		 List<String> lista=new LinkedList<String>();
    		 	lista.add("10.0.0.93");
    		 	/*lista.add("10.0.0.2");
	    		lista.add("10.0.0.3");
	    		lista.add("10.0.0.5");
				lista.add("10.0.0.6"); 
				lista.add("10.0.0.7"); 
				lista.add("10.0.0.9"); 
				lista.add("10.0.0.10");
				lista.add("10.0.0.11");
				lista.add("10.0.0.15");
				lista.add("10.0.0.17");
				lista.add("10.0.0.21");
				lista.add("10.0.0.22");
				lista.add("10.0.0.23");
				lista.add("10.0.0.25");
				lista.add("10.0.0.26");
				lista.add("10.0.0.27");
				lista.add("10.0.0.29");
				lista.add("10.0.0.30");
				lista.add("10.0.0.31");
				lista.add("10.0.0.32");
				lista.add("10.0.0.33");
				lista.add("10.0.0.34");
				lista.add("10.0.0.35");
				lista.add("10.0.0.36");
				lista.add("10.0.0.37");
				lista.add("10.0.0.38");
				lista.add("10.0.0.39");
				lista.add("10.0.0.40");
				lista.add("10.0.0.41");
				lista.add("10.0.0.42");
				lista.add("10.0.0.43");
				lista.add("10.0.0.44");
				lista.add("10.0.0.45");
				lista.add("10.0.0.46");
				lista.add("10.0.0.47");
				lista.add("10.0.0.48");
				lista.add("10.0.0.49");
				lista.add("10.0.0.52");
				lista.add("10.0.0.53");
				lista.add("10.0.0.54");
				lista.add("10.0.0.56");
				lista.add("10.0.0.57");
				lista.add("10.0.0.58");
				lista.add("10.0.0.61");
				lista.add("10.0.0.62");
				lista.add("10.0.0.63");
				lista.add("10.0.0.65");
				lista.add("10.0.0.66");
				lista.add("10.0.0.67");
				lista.add("10.0.0.68");
				lista.add("10.0.0.70");
				lista.add("10.0.0.71");
				lista.add("10.0.0.72");
				lista.add("10.0.0.73");
				lista.add("10.0.0.74");
				lista.add("10.0.0.75");
				lista.add("10.0.0.77");
				lista.add("10.0.0.78");
				lista.add("10.0.0.79");
				lista.add("10.0.0.80");
				lista.add("10.0.0.81");
				lista.add("10.0.0.82");
				lista.add("10.0.0.83");
				lista.add("10.0.0.84");
				lista.add("10.0.0.85");
				lista.add("10.0.0.86");
				lista.add("10.0.0.89");
				lista.add("10.0.0.90");
				lista.add("10.0.0.95");
				lista.add("10.0.0.96");
				lista.add("10.0.0.100"); 
				lista.add("10.0.0.101"); 
				lista.add("10.0.0.102"); 
				lista.add("10.0.0.103"); 
				lista.add("10.0.0.104"); 
				lista.add("10.0.0.105"); 
				lista.add("10.0.0.106"); 
				lista.add("10.0.0.107"); 
				lista.add("10.0.0.109"); 
				lista.add("10.0.0.110"); 
				lista.add("10.0.0.111"); 
				lista.add("10.0.0.112"); 
				lista.add("10.0.0.113"); 
				lista.add("10.0.0.115"); 
				lista.add("10.0.0.116"); 
				lista.add("10.0.0.117"); 
				lista.add("10.0.0.127"); 
				lista.add("10.0.0.129"); 
				lista.add("10.0.0.130"); 
				lista.add("10.0.0.131"); 
				lista.add("10.0.0.132"); 
				lista.add("10.0.0.135"); 
				lista.add("10.0.0.136"); 
				lista.add("10.0.0.138"); 
				lista.add("10.0.0.139"); 
				lista.add("10.0.0.140"); 
				lista.add("10.0.0.141"); 
				lista.add("10.0.0.143"); 
				lista.add("10.0.0.146"); 
				lista.add("10.0.0.147"); 
				lista.add("10.0.0.148"); 
				lista.add("10.0.0.151"); 
				lista.add("10.0.0.153"); 
				lista.add("10.0.0.154"); 
				lista.add("10.0.0.155"); 
				lista.add("10.0.0.158"); 
				lista.add("10.0.0.159"); 
				lista.add("10.0.0.161"); 
				lista.add("10.0.0.163"); 
				lista.add("10.0.0.164"); 
				lista.add("10.0.0.166"); 
				lista.add("10.0.0.167"); 
				lista.add("10.0.0.168"); 
				lista.add("10.0.0.171"); 
				lista.add("10.0.0.172"); 
				lista.add("10.0.0.174"); 
				lista.add("10.0.0.177"); 
				lista.add("10.0.0.179"); 
				lista.add("10.0.0.180"); 
				lista.add("10.0.0.182"); 
				lista.add("10.0.0.183"); 
				lista.add("10.0.0.184"); 
				lista.add("10.0.0.185"); 
				lista.add("10.0.0.186"); 
				lista.add("10.0.0.187"); 
				lista.add("10.0.0.188"); 
				lista.add("10.0.0.189"); 
				lista.add("10.0.0.190"); 
				lista.add("10.0.0.191"); 
				lista.add("10.0.0.193"); 
				lista.add("10.0.0.196"); 
				lista.add("10.0.0.198"); 
				lista.add("10.0.0.199"); 
				lista.add("10.0.0.200"); 
				lista.add("10.0.0.202"); 
				lista.add("10.0.0.203"); 
				lista.add("10.0.0.205"); 
				lista.add("10.0.0.218"); 
				lista.add("10.0.0.227");
				lista.add("10.0.0.234"); 
				lista.add("10.0.0.243"); 
				lista.add("10.0.0.245"); 
				lista.add("10.0.0.253"); 
				lista.add("10.0.1.2");
				lista.add("10.0.1.3");
				lista.add("10.0.1.4"); 
				lista.add("10.0.1.6"); 
				lista.add("10.0.1.13");
				lista.add("10.0.1.14");
				lista.add("10.0.1.15");
				lista.add("10.0.1.18");
				lista.add("10.0.1.19");
				lista.add("10.0.1.23");
				lista.add("10.0.1.31");
				lista.add("10.0.1.32");
				lista.add("10.0.1.33");
				lista.add("10.0.1.35");
				lista.add("10.0.1.36");
				lista.add("10.0.1.37");
				lista.add("10.0.1.38");
				lista.add("10.0.1.113"); 
				lista.add("10.0.1.114"); 
				lista.add("10.0.3.5"); 
				lista.add("10.0.3.11");
				lista.add("10.0.3.12");
				lista.add("10.0.3.14");
				lista.add("10.0.10.89"); 
				lista.add("10.0.15.204");
				lista.add("10.0.15.213");
				lista.add("10.0.15.214");
				lista.add("10.0.15.217");
				lista.add("10.0.15.231");
				lista.add("10.0.15.255");
				lista.add("192.168.0.1");
				lista.add("224.0.0.22");
				lista.add("224.0.0.251");
				lista.add("224.0.0.252");
				*/
				
				String etcsource="d:\\etc\\etc.dll";
		
				//1469117234000 131584 --ok
				
				Iterator<String> iterator = lista.iterator();
			    while(iterator.hasNext()) {
			    	
			    	String pth="\\\\"+iterator.next()+"\\c$\\Program Files\\Materials Control\\etc.dll";
			    	//String pth="\\\\"+iterator.next()+"\\c$\\Program Files (x86)\\Materials Control\\etc.dll";
			    	
			    	File f = new File(pth);
			    	
					if(f.exists() && !f.isDirectory()) { 
					
						System.out.println(pth+" "+f.lastModified()+" "+f.length());
						//\\10.0.0.93\c$\Program Files\Materials Control\etc.dll 1457099490000 131584
						/*
					    try {
					        Files.copy(Paths.get(etcsource), Paths.get(pth),StandardCopyOption.REPLACE_EXISTING);
				            System.out.println("Copied");
				        } catch (IOException e) {
				            System.out.println(e.toString());
				        }
					    */
					}
					
			    }
				
				System.out.println("generated 2 days!");
				
    	}catch(Exception e){
    		e.printStackTrace();
    	}
    }
	
	public void createFile(List<MicrosCheck> lDetalle) {
		try{
			
        }
        catch(Exception e){
            e.printStackTrace();
        }
    }
	
	public String getFolderName() {
		return folderName;
	}

	public void setFolderName(String folderName) {
		this.folderName = folderName;
	}
}

