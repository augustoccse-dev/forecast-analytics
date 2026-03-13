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
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.delfines.business.RecepcionBo;
import com.delfines.vo.Arrival;
import com.delfines.vo.Usuario;
import com.delfines.vo.Value;

/**
 * @author imssbora
 */
@Controller
public class SpecialController {
   
	@Autowired
    private HttpServletRequest request;
	
	@RequestMapping(path={"/special"},method=RequestMethod.GET)
	public String registroPago(Model model,HttpServletRequest request) {
		//Usuario pUsuario=(Usuario)request.getSession().getAttribute("p_usuario");
	    //if(pUsuario!=null&&pUsuario.getIdUsuario()>0){
	    	RecepcionBo bo=new RecepcionBo();  
	 	    String fechaHoy=bo.getDate();
	 	    model.addAttribute("fechaHoy", fechaHoy);
	 	    
	        return "special";   
	    /*}else{
	    	request.getSession().removeAttribute("p_usuario");
	    	return "login";
	    }*/
	}
	
	@RequestMapping(path={"/lista-special"},method=RequestMethod.GET)
    public ModelAndView reporteLeads(String fechaArrival,Model model,HttpServletRequest request) {
	   List<Arrival> lista = new ArrayList<Arrival>();
	   RecepcionBo bo=new RecepcionBo();
	   
	   lista = bo.listArrivalsSpecial(fechaArrival);
	   
	   request.getSession().setAttribute("fechaArrival", fechaArrival);
	   
	   ModelAndView mv = new ModelAndView("/special-tabla");
	   mv.addObject("lista",lista);
	   return mv;
    }
	
	//---
	/***********************************INICIO*/
   @RequestMapping(path={"get-reservation"},method=RequestMethod.GET)
   @ResponseBody
   public Value getReservation(Integer resvNameId,Model model,HttpServletRequest request) throws Exception {
	   Usuario pUsuario=(Usuario)request.getSession().getAttribute("p_usuario");
	   
	   if(pUsuario!=null&&pUsuario.getIdUsuario()>0){
		   request.getSession().setAttribute("resvNameId", resvNameId);
	   }
	   
	   model.addAttribute("resvNameId", resvNameId);
	   
	   request.getSession().setAttribute("resvNameId",resvNameId);
	   
	   Value target=new Value();
	   target.setDenominacion("reservation");
	   return target;
   }
   
   @RequestMapping(path={"/reservation"},method=RequestMethod.GET)
   public String registroReservation(Model model,HttpServletRequest request) {
	   //Usuario pUsuario=(Usuario)request.getSession().getAttribute("p_usuario");
	   //if(pUsuario!=null&&pUsuario.getIdUsuario()>0){
		   try{
			   RecepcionBo bo=new RecepcionBo();  
			   
			   Integer resvNameId=(Integer)request.getSession().getAttribute("resvNameId");
			   
			   Arrival reservation=bo.getReservation(resvNameId);
			   
			   model.addAttribute("reservation", reservation);
		   }catch(Exception e){
			   e.printStackTrace();
		   }
		   return "/reservation";
	   //}else{
		 //  return "login";
	   //}
   }
   /***********************************FIN*/
	
	
}