package com.delfines.spring.controller;

import javax.servlet.http.HttpServletRequest;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import com.delfines.vo.Usuario;

@Controller
public class InitController {
   
   @RequestMapping(path={"/"},method=RequestMethod.GET)
   public String sayHello(Model model,HttpServletRequest request) {
	   try{
		   request.getSession().removeAttribute("p_usuario");
	   }catch(Exception e){
		   e.printStackTrace();
	   }
       return "login";
   }
   
   @RequestMapping(path={"/inicio"},method=RequestMethod.GET)
   public String  inicio(Model model,HttpServletRequest request) {
	   Usuario pUsuario=(Usuario)request.getSession().getAttribute("p_usuario");
	   if(pUsuario!=null&&pUsuario.getIdUsuario()>0){
		   return "index";
	   }else{
		   return "login";
	   }
   }
   
}
