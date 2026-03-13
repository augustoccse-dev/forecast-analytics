package com.delfines.spring.controller;

import javax.servlet.http.HttpServletRequest;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import com.delfines.Constante;
import com.delfines.business.RecepcionBo;
import com.delfines.business.UsuarioBo;
import com.delfines.vo.Usuario;

@Controller
public class InitController {
   
   @RequestMapping(path={"/"},method=RequestMethod.GET)
   public String logOut(Model model,HttpServletRequest request) {
	   RecepcionBo bo=new RecepcionBo();  
	   String fechaHoy=bo.getDate();
	   model.addAttribute("fechaHoy", fechaHoy);
	   
       return "arrivals";   
   }
   
   
}
