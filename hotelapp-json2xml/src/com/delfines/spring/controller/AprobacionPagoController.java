package com.delfines.spring.controller;

import java.util.LinkedList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.delfines.Constante;
import com.delfines.business.RegistroPagoBo;
import com.delfines.business.UsuarioBo;
import com.delfines.vo.Pago;
import com.delfines.vo.Usuario;
import com.delfines.vo.Value;

@Controller
public class AprobacionPagoController {
	
	/**
	 * PRIMERO SE VALIDA POR EL CONTRALOR
	 */
	 @RequestMapping(path={"/valida-pagos"},method=RequestMethod.GET)
	   public String validaPago(Model model,HttpServletRequest request) {
		   Usuario pUsuario=(Usuario)request.getSession().getAttribute("p_usuario");
		   if(pUsuario!=null&&pUsuario.getIdUsuario()>0){
		       return "valida-pagos";
		   }else{
			   return "login";
		   }
	   }
	 
		@RequestMapping(path={"/lista-valida-pagos"},method=RequestMethod.GET)
	   @ResponseBody
	   public ModelAndView buscarListaPagosValida(Model model,HttpServletRequest request) {
		   Usuario pUser=(Usuario)request.getSession().getAttribute("p_usuario");
		   
		   RegistroPagoBo bo=new RegistroPagoBo(); 
		   List<Pago>  lista=bo.listAprobacionPendiente(Constante.ESTADO_PAGO_PENDIENTE_0);
		   
		   ModelAndView mv = new ModelAndView("valida-pagos-tabla");
		   mv.addObject("lista",lista);
		   return mv;
	   }

	   @RequestMapping(path={"/guardar-validacion-masivo"},method=RequestMethod.GET)
	   @ResponseBody
	    public ModelAndView guardarAprobacionMasivoValida(String apruebaIdPagos,String passwd,Model model,HttpServletRequest request) throws Exception {
	 	   Usuario pUser=(Usuario)request.getSession().getAttribute("p_usuario");
	 	   
	 	   UsuarioBo usuarioBo=new UsuarioBo();
	 	   
		   Integer pk=usuarioBo.validaUsuario(pUser.getUsername(),passwd);
		   
		   RegistroPagoBo bo=new RegistroPagoBo();
		   if(pk>0){
		 	   Integer id=bo.guardarAprobacionMasivo(apruebaIdPagos,Constante.ESTADO_PAGO_VALIDADO_1,"",pUser);
		   }else{
			   throw new Exception("Credenciales incorrectas, porfavor ingrese credenciales válidas");
		   }
		   List<Pago>  lista=bo.listAprobacionPendiente(Constante.ESTADO_PAGO_PENDIENTE_0);
		   
		   ModelAndView mv = new ModelAndView("valida-pagos-tabla");
		   mv.addObject("lista",lista);
		   return mv;
	    }
	   
	   @RequestMapping(path={"/listar-ficha-proveedor-valida"},method=RequestMethod.GET)
	   @ResponseBody
	    public ModelAndView listarFichaProveedorValida(Integer idProveedor,String proveedor,Integer idBanco,String banco,Model model,HttpServletRequest request) throws Exception {
	 	   Usuario pUser=(Usuario)request.getSession().getAttribute("p_usuario");
	 	   
	 	   RegistroPagoBo bo=new RegistroPagoBo();
	 	   List<Pago>  lista=bo.listFichaProveedor(idProveedor,idBanco,Constante.PERFIL_VALIDA);
		   
		   ModelAndView mv = new ModelAndView("valida-pagos-ficha");
		   mv.addObject("lista",lista);
		   mv.addObject("proveedor",proveedor);
		   mv.addObject("banco",banco);
		   return mv;
	    }
	   
	   @RequestMapping(path={"/listar-ficha-proveedor-aprueba"},method=RequestMethod.GET)
	   @ResponseBody
	    public ModelAndView listarFichaProveedorAprueba(Integer idProveedor,String proveedor,Integer idBanco,String banco,Model model,HttpServletRequest request) throws Exception {
	 	   Usuario pUser=(Usuario)request.getSession().getAttribute("p_usuario");
	 	   
	 	   RegistroPagoBo bo=new RegistroPagoBo();
	 	   List<Pago>  lista=bo.listFichaProveedor(idProveedor,idBanco,Constante.PERFIL_APRUEBA);
		   
		   ModelAndView mv = new ModelAndView("aprueba-pagos-ficha");
		   mv.addObject("lista",lista);
		   mv.addObject("proveedor",proveedor);
		   mv.addObject("banco",banco);
		   return mv;
	    }
	   
	   /**
		 * SEGUNDO SE APRUEBA POR EL PAGADOR
		 */
	   @RequestMapping(path={"/aprueba-pagos"},method=RequestMethod.GET)
	   public String apruebaPago(Model model,HttpServletRequest request) {
		   Usuario pUsuario=(Usuario)request.getSession().getAttribute("p_usuario");
		   if(pUsuario!=null&&pUsuario.getIdUsuario()>0){
		       return "aprueba-pagos";
		   }else{
			   return "login";
		   }
	   }
	   
	   @RequestMapping(path={"/lista-aprueba-pagos"},method=RequestMethod.GET)
	   @ResponseBody
	   public ModelAndView buscarListaPagosAprueba(Model model,HttpServletRequest request) {
		   Usuario pUser=(Usuario)request.getSession().getAttribute("p_usuario");
		   
		   RegistroPagoBo bo=new RegistroPagoBo(); 
		   List<Pago>  lista=bo.listAprobacionPendiente(Constante.ESTADO_PAGO_VALIDADO_1);
		   
		   ModelAndView mv = new ModelAndView("aprueba-pagos-tabla");
		   mv.addObject("lista",lista);
		   return mv;
	   }

	   @RequestMapping(path={"/guardar-aprobacion-masivo"},method=RequestMethod.GET)
	    @ResponseBody
	    public ModelAndView guardarAprobacionMasivoAprueba(String apruebaIdPagos,String passwd,Model model,HttpServletRequest request) throws Exception{
		   Usuario pUser=(Usuario)request.getSession().getAttribute("p_usuario");
		   
		   UsuarioBo usuarioBo=new UsuarioBo();   
		   Integer pk=usuarioBo.validaUsuario(pUser.getUsername(),passwd);
		   
		   RegistroPagoBo bo=new RegistroPagoBo();
		   if(pk>0){
			   Integer id=bo.guardarAprobacionMasivo(apruebaIdPagos,Constante.ESTADO_PAGO_APROBADO_2,"",pUser);
		   }else{
			   throw new Exception("Credenciales incorrectas, porfavor ingrese credenciales válidas");
		   }
		   
	 	   List<Pago>  lista=bo.listAprobacionPendiente(Constante.ESTADO_PAGO_VALIDADO_1);
		   
		   ModelAndView mv = new ModelAndView("aprueba-pagos-tabla");
		   mv.addObject("lista",lista);
		   return mv;
	    }
	   
	   
	   
	   
}