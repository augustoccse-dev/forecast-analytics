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
import java.util.List;
import java.util.concurrent.TimeUnit;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.io.filefilter.AgeFileFilter;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

import com.delfines.Constante;
import com.delfines.business.RegistroChequeBo;
import com.delfines.business.UsuarioBo;
import com.delfines.vo.Usuario;
import com.delfines.vo.Value;
import com.fasterxml.jackson.core.JsonFactory;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;

@Controller
public class RegistroChequeController {
	
	@RequestMapping(path={"/registro-cheque"},method=RequestMethod.GET)
	public String registroPago(Model model,HttpServletRequest request) {
	   Usuario pUsuario=(Usuario)request.getSession().getAttribute("p_usuario");
	   if(pUsuario!=null&&pUsuario.getIdUsuario()>0){
		   RegistroChequeBo bo=new RegistroChequeBo();  
		   String fechaHoy=bo.getDate();
		   model.addAttribute("fechaHoy", fechaHoy);
		   
	       return "registro-cheque";
	   }else{
		   return "login";
	   }
	}
	
	@RequestMapping(path={"/reenvia-xmlgosocket"},method=RequestMethod.GET)
	@ResponseBody
	public String registroPago(String fecha,Integer idMicros,String serie,String numero,Model model,HttpServletRequest request) {
		String result="";
		serie=serie.trim().toUpperCase();
		numero=numero.trim().toUpperCase();
		try{
			String _PATH_SOURCE="";
			String _PATH_TARGET="";
			if(idMicros==31){
				_PATH_SOURCE="\\\\10.0.0.127\\outXML\\json\\31\\";
				_PATH_TARGET="\\\\10.0.0.227\\Cmds\\";
			}else if(idMicros==33){
				_PATH_SOURCE="\\\\10.0.0.127\\outXML\\json\\33\\";
				_PATH_TARGET="\\\\10.0.0.205\\Cmds\\";
			}else if(idMicros==36){
				_PATH_SOURCE="\\\\10.0.0.127\\outXML\\json\\36\\";
				_PATH_TARGET="\\\\10.0.0.206\\Cmds\\";
			}else if(idMicros==43){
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
				System.out.println("from: "+sb.toString());
				
				StringBuffer ds=new StringBuffer();
            	ds.append(target.getAbsolutePath()).append("\\").append(origen);
            	System.out.println("to: "+ds.toString());
    			
            	r.copyFile(new File(sb.toString()),new File(ds.toString()));
            	
            	result="Se regenero el archivo XML correspondiente al comprobante "+serie+"-"+numero+"";
			}else{
				result="El archivo Json correspondiente al comprobante "+serie+"-"+numero+" no encontrado";
			}
		}catch(Exception e){
			e.printStackTrace();
			result="Error en el procedimiento de generacion del archivo : "+e.getMessage();
		}
		return result;
	}
	
}
