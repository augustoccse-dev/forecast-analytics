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

public class SendEtcDll {
	
	private String folderName;
	
	///\\10.0.0.17\c$\Program Files\Materials Control\etc.dll 1469117234000 131584
	
	public static void main(String[] args) {
    	try{
    		 List<String> lista=new LinkedList<String>();
			 //lista.add("10.0.0.7");//restomatic
			 //lista.add("10.0.0.21");//jpolar
			 //lista.add("10.0.0.30");//czuniga
			 //lista.add("10.0.0.31");//jperez
			 //lista.add("10.0.0.32");//gorrego
			 //lista.add("10.0.0.35");//ezeballos
			 //lista.add("10.0.0.36");//phuaman	 7040
			 //lista.add("10.0.0.39");
			 //lista.add("10.0.0.41");
			 //lista.add("10.0.0.53");//jramirez
			 //lista.add("10.0.0.80");//nrios
			 //lista.add("10.0.0.101");//fcachas
    		   lista.add("10.0.0.98");//susana mendoza
		
				Iterator<String> iterator = lista.iterator();
			    while(iterator.hasNext()) {
			    	
			    	String ipdest=iterator.next();
			    	
			    	String etcsource="C:\\RSCONCAR\\RSCONCAR.EXE";//13.65
			    	String pth="\\\\"+ipdest+"\\c$\\RSCONCAR\\RSCONCAR.EXE";
			    	
			    	File f = new File(pth);
			    	
					
					
						System.out.println(pth+" "+f.lastModified()+" "+f.length());
					    try {
					        Files.copy(Paths.get(etcsource), Paths.get(pth),StandardCopyOption.REPLACE_EXISTING);
				            System.out.println("Copied");
				        } catch (IOException e) {
				            System.out.println(e.toString());
				        }
					
					
					//================
					etcsource="C:\\RSCONCAR\\CPMOVI45.pdf";
			    	pth="\\\\"+ipdest+"\\c$\\RSCONCAR\\CPMOVI45.pdf";
			    	
			    	f = new File(pth);
			    	
					
						System.out.println(pth+" "+f.lastModified()+" "+f.length());
					    try {
					        Files.copy(Paths.get(etcsource), Paths.get(pth),StandardCopyOption.REPLACE_EXISTING);
				            System.out.println("Copied");
				        } catch (IOException e) {
				            System.out.println(e.toString());
				        }
					
					//================
					etcsource="C:\\RSCONCAR\\CPMOVI46.pdf";
			    	pth="\\\\"+ipdest+"\\c$\\RSCONCAR\\CPMOVI46.pdf";
			    	
			    	f = new File(pth);
			    	
					
						System.out.println(pth+" "+f.lastModified()+" "+f.length());
					    try {
					        Files.copy(Paths.get(etcsource), Paths.get(pth),StandardCopyOption.REPLACE_EXISTING);
				            System.out.println("Copied");
				        } catch (IOException e) {
				            System.out.println(e.toString());
				        }
					
					//================
					
					etcsource="C:\\RSCONCAR\\CPMOVI47.pdf";
			    	pth="\\\\"+ipdest+"\\c$\\RSCONCAR\\CPMOVI47.pdf";
			    	
			    	f = new File(pth);
			    	
					
						System.out.println(pth+" "+f.lastModified()+" "+f.length());
					    try {
					        Files.copy(Paths.get(etcsource), Paths.get(pth),StandardCopyOption.REPLACE_EXISTING);
				            System.out.println("Copied");
				        } catch (IOException e) {
				            System.out.println(e.toString());
				        }
					
					//================
					etcsource="C:\\RSCONCAR\\CPMOVI48.pdf";
			    	pth="\\\\"+ipdest+"\\c$\\RSCONCAR\\CPMOVI48.pdf";
			    	
			    	f = new File(pth);
			    	
					
						System.out.println(pth+" "+f.lastModified()+" "+f.length());
					    try {
					        Files.copy(Paths.get(etcsource), Paths.get(pth),StandardCopyOption.REPLACE_EXISTING);
				            System.out.println("Copied");
				        } catch (IOException e) {
				            System.out.println(e.toString());
				        }
					
					
					//================
					etcsource="C:\\RSCONCAR\\CPMOVI49.pdf";
			    	pth="\\\\"+ipdest+"\\c$\\RSCONCAR\\CPMOVI49.pdf";
			    	
			    	f = new File(pth);
			    	
					
						System.out.println(pth+" "+f.lastModified()+" "+f.length());
					    try {
					        Files.copy(Paths.get(etcsource), Paths.get(pth),StandardCopyOption.REPLACE_EXISTING);
				            System.out.println("Copied");
				        } catch (IOException e) {
				            System.out.println(e.toString());
				        }
					
					//================
					etcsource="C:\\RSCONCAR\\CTUTIL15A.pdf";
			    	pth="\\\\"+ipdest+"\\c$\\RSCONCAR\\CTUTIL15A.pdf";
			    	
			    	f = new File(pth);
			    	
					
						System.out.println(pth+" "+f.lastModified()+" "+f.length());
					    try {
					        Files.copy(Paths.get(etcsource), Paths.get(pth),StandardCopyOption.REPLACE_EXISTING);
				            System.out.println("Copied");
				        } catch (IOException e) {
				            System.out.println(e.toString());
				        }
					
					//================
					etcsource="C:\\RSCONCAR\\CTUTIL15B.pdf";
			    	pth="\\\\"+ipdest+"\\c$\\RSCONCAR\\CTUTIL15B.pdf";
			    	
			    	f = new File(pth);
			    	
					
						System.out.println(pth+" "+f.lastModified()+" "+f.length());
					    try {
					        Files.copy(Paths.get(etcsource), Paths.get(pth),StandardCopyOption.REPLACE_EXISTING);
				            System.out.println("Copied");
				        } catch (IOException e) {
				            System.out.println(e.toString());
				        }
					//================
					
					etcsource="C:\\RSCONCAR\\CTUTIL15C.pdf";
			    	pth="\\\\"+ipdest+"\\c$\\RSCONCAR\\CTUTIL15C.pdf";
			    	
			    	f = new File(pth);
			    	
					
						System.out.println(pth+" "+f.lastModified()+" "+f.length());
					    try {
					        Files.copy(Paths.get(etcsource), Paths.get(pth),StandardCopyOption.REPLACE_EXISTING);
				            System.out.println("Copied");
				        } catch (IOException e) {
				            System.out.println(e.toString());
				        }
					//================
					
					etcsource="C:\\RSCONCAR\\CTUTIL15D.pdf";
			    	pth="\\\\"+ipdest+"\\c$\\RSCONCAR\\CTUTIL15D.pdf";
			    	
			    	f = new File(pth);
			    	
					
						System.out.println(pth+" "+f.lastModified()+" "+f.length());
					    try {
					        Files.copy(Paths.get(etcsource), Paths.get(pth),StandardCopyOption.REPLACE_EXISTING);
				            System.out.println("Copied");
				        } catch (IOException e) {
				            System.out.println(e.toString());
				        }
					
					    //================
					etcsource="C:\\RSCONCAR\\CTUTIL15E.pdf";
			    	pth="\\\\"+ipdest+"\\c$\\RSCONCAR\\CTUTIL15E.pdf";
			    	
			    	f = new File(pth);
			    	
					
						System.out.println(pth+" "+f.lastModified()+" "+f.length());
					    try {
					        Files.copy(Paths.get(etcsource), Paths.get(pth),StandardCopyOption.REPLACE_EXISTING);
				            System.out.println("Copied");
				        } catch (IOException e) {
				            System.out.println(e.toString());
				        }
					//================
					etcsource="C:\\RSCONCAR\\CTUTIL0501.pdf";
			    	pth="\\\\"+ipdest+"\\c$\\RSCONCAR\\CTUTIL0501.pdf";
			    	
			    	f = new File(pth);
			    	
					
						System.out.println(pth+" "+f.lastModified()+" "+f.length());
					    try {
					        Files.copy(Paths.get(etcsource), Paths.get(pth),StandardCopyOption.REPLACE_EXISTING);
				            System.out.println("Copied");
				        } catch (IOException e) {
				            System.out.println(e.toString());
				        }
					
					//================
					etcsource="C:\\RSCONCAR\\CTUTIL0502.pdf";
			    	pth="\\\\"+ipdest+"\\c$\\RSCONCAR\\CTUTIL0502.pdf";
			    	
			    	f = new File(pth);
			    	
					
						System.out.println(pth+" "+f.lastModified()+" "+f.length());
					    try {
					        Files.copy(Paths.get(etcsource), Paths.get(pth),StandardCopyOption.REPLACE_EXISTING);
				            System.out.println("Copied");
				        } catch (IOException e) {
				            System.out.println(e.toString());
				        }
					//================
					
					
					etcsource="C:\\RSCONCAR\\CTUTIL15B.XLSX";
			    	pth="\\\\"+ipdest+"\\c$\\RSCONCAR\\CTUTIL15B.XLSX";
			    	
			    	f = new File(pth);
			    	
					
						System.out.println(pth+" "+f.lastModified()+" "+f.length());
					    try {
					        Files.copy(Paths.get(etcsource), Paths.get(pth),StandardCopyOption.REPLACE_EXISTING);
				            System.out.println("Copied");
				        } catch (IOException e) {
				            System.out.println(e.toString());
				        }
					
					//================
					
					etcsource="C:\\RSCONCAR\\CTUTIL15C.XLSX";
			    	pth="\\\\"+ipdest+"\\c$\\RSCONCAR\\CTUTIL15C.XLSX";
			    	
			    	f = new File(pth);
			    	
					
						System.out.println(pth+" "+f.lastModified()+" "+f.length());
					    try {
					        Files.copy(Paths.get(etcsource), Paths.get(pth),StandardCopyOption.REPLACE_EXISTING);
				            System.out.println("Copied");
				        } catch (IOException e) {
				            System.out.println(e.toString());
				        }
					
					//================
					
					etcsource="C:\\RSCONCAR\\CTUTIL15F.XLSX";
			    	pth="\\\\"+ipdest+"\\c$\\RSCONCAR\\CTUTIL15F.XLSX";
			    	
			    	f = new File(pth);
			    	
					
						System.out.println(pth+" "+f.lastModified()+" "+f.length());
					    try {
					        Files.copy(Paths.get(etcsource), Paths.get(pth),StandardCopyOption.REPLACE_EXISTING);
				            System.out.println("Copied");
				        } catch (IOException e) {
				            System.out.println(e.toString());
				        }
					
					//================
					
			    }
				
				System.out.println("generated !");
				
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

