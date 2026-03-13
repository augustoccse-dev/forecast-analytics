package com.delfines.spring.controller;

import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.io.IOUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;

import com.delfines.business.RecepcionBo;
import com.delfines.vo.Arrival;
import com.delfines.vo.Usuario;

/**
 * @author imssbora
 */
@Controller
public class ArrivalsController {
   
	@Autowired
    private HttpServletRequest request;
	
	@RequestMapping(path={"/arrivals"},method=RequestMethod.GET)
	public String registroPago(Model model,HttpServletRequest request) {
		Usuario pUsuario=(Usuario)request.getSession().getAttribute("p_usuario");
	    if(pUsuario!=null&&pUsuario.getIdUsuario()>0){
	    	RecepcionBo bo=new RecepcionBo();  
	 	    String fechaHoy=bo.getDate();
	 	    model.addAttribute("fechaHoy", fechaHoy);
	 	   
	        return "arrivals";   
	    }else{
	    	request.getSession().removeAttribute("p_usuario");
	    	return "login";
	    }
	}
	
	@RequestMapping(path={"/lista-arrivals"},method=RequestMethod.GET)
    public ModelAndView reporteLeads(String fechaArrival,Model model,HttpServletRequest request) {
	   List<Arrival> lista = new ArrayList<Arrival>();
	   RecepcionBo bo=new RecepcionBo();
	   
	   lista = bo.listArrivals(fechaArrival);
	   
	   request.getSession().setAttribute("fechaArrival", fechaArrival);
	   
	   ModelAndView mv = new ModelAndView("/arrivals-tabla");
	   mv.addObject("lista",lista);
	   return mv;
    }
	
	@RequestMapping(value="/downloadFile")
    public void getLogFile(HttpSession session,HttpServletResponse response) throws Exception {
        try {
        	 String fechaArrival=(String)request.getSession().getAttribute("fechaArrival");
        	 if(fechaArrival!=null&&fechaArrival.trim().length()>0){
        		 String uploadsDir = "/uploads/";
        		 
        		 String timestamp = String.valueOf(System.currentTimeMillis());
        		 String mergefilename="DELFINESATTACHMENT"+timestamp+".pdf";
        		 
                 String realPathtoUploads =  request.getServletContext().getRealPath(uploadsDir);
                 realPathtoUploads=realPathtoUploads+"\\";
                 
                 FileAttachment att=new FileAttachment(realPathtoUploads,mergefilename); 
                 att.createFile(fechaArrival);
                 
            	 String filePath = realPathtoUploads+mergefilename;
                 File fileToDownload = new File(filePath);
                 InputStream inputStream = new FileInputStream(fileToDownload);
                 response.setContentType("application/force-download");
                 response.setHeader("Content-Disposition", "attachment; filename="+mergefilename); 
                 IOUtils.copy(inputStream, response.getOutputStream());
                 response.flushBuffer();
                 inputStream.close();
        	 }
        } catch (Exception e){
            e.printStackTrace();
        }
    }
	
}