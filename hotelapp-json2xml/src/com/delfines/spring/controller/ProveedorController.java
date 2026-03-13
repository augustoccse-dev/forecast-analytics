
package com.delfines.spring.controller;

import java.util.LinkedList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;

import com.delfines.Constante;
import com.delfines.business.RegistroPagoBo;
import com.delfines.vo.Proveedor;
import com.delfines.vo.Usuario;
import com.delfines.vo.Value;

/**
 * @author imssbora
 */
@Controller
public class ProveedorController {
   
   @RequestMapping(path={"/mante-empresa"},method=RequestMethod.GET)
   public String manteEmpresa(Model model,HttpServletRequest request) {
	   Usuario pUsuario=(Usuario)request.getSession().getAttribute("p_usuario");
	   if(pUsuario!=null&&pUsuario.getIdUsuario()>0){
	       return "mante-empresa";
	   }else{
		   return "login";
	   }
   }
	
   @RequestMapping(path={"/lista-proveedor"},method=RequestMethod.GET)
   public ModelAndView listaServicios(Model model,HttpServletRequest request) {
	    RegistroPagoBo servicio=new RegistroPagoBo();
	    List lServicios=servicio.listaProveedor();
	   
		ModelAndView mv = new ModelAndView("mante-servicio-tabla");
		mv.addObject("lServicios",lServicios);
		return mv;
   }
   
   @RequestMapping(path={"/registro-proveedor"},method=RequestMethod.GET)
   public ModelAndView registroProveedor(Integer idProveedor,String denominacion,String ruc,Double saldoInicial,Model model,HttpServletRequest request) {
	    Integer res=Constante.ID_INICIAL; 
	    RegistroPagoBo servicio=new RegistroPagoBo();
	    Usuario pUsuario=(Usuario)request.getSession().getAttribute("p_usuario");
	    if(idProveedor>0){
	    	res=servicio.actualizaProveedor(idProveedor,denominacion,ruc,saldoInicial,pUsuario);
	    }else{
	    	res=servicio.registraProveedor(denominacion,ruc,saldoInicial,pUsuario);
	    }
	    
	    List lServicios=new LinkedList<Proveedor>();
	    if(res>0){
	    	lServicios=servicio.listaProveedor();	
	    }
		ModelAndView mv = new ModelAndView("mante-proveedor-tabla");
		mv.addObject("lServicios",lServicios);
		return mv;
   }
   
   
   @RequestMapping(path={"/eliminar-proveedor"},method=RequestMethod.GET)
   public ModelAndView eliminarServicio(Integer idProveedor,Model model,HttpServletRequest request) {
	    Integer res=Constante.ID_INICIAL; 
	    RegistroPagoBo servicio=new RegistroPagoBo();
	    Usuario pUsuario=(Usuario)request.getSession().getAttribute("p_usuario");
	    if(idProveedor>0){
	    	res=servicio.eliminarProveedor(idProveedor,pUsuario);
	    }
	    
	    List lServicios=new LinkedList<Proveedor>();
	    if(res>0){
	    	lServicios=servicio.listaProveedor();	
	    }
		ModelAndView mv = new ModelAndView("mante-proveedor-tabla");
		mv.addObject("lServicios",lServicios);
		return mv;
   }
   
   
}
