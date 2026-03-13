package com.delfines.spring.controller;

import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.delfines.business.RegistroPagoBo;
import com.delfines.vo.Pago;
import com.delfines.vo.Usuario;
import com.delfines.vo.Value;

@Controller
public class RegistroPagoController {
	
	   @RequestMapping(path={"/registro-pago"},method=RequestMethod.GET)
	   public String registroPago(Model model,HttpServletRequest request) {
		   Usuario pUsuario=(Usuario)request.getSession().getAttribute("p_usuario");
		   if(pUsuario!=null&&pUsuario.getIdUsuario()>0){
			   RegistroPagoBo bo=new RegistroPagoBo();  
			   
			   List<Value> lProveedor=bo.listarProveedor();
			   List<Value> lBanco=bo.listarBanco();
			   String fechaHoy=bo.getDate();
			   
			   model.addAttribute("lProveedor", lProveedor);
			   model.addAttribute("lBanco", lBanco);
			   model.addAttribute("fechaHoy", fechaHoy);
			   
		       return "registro-pago";
		   }else{
			   return "login";
		   }
	   }
	  
	   @RequestMapping(path={"/buscar-pagos-inicio"},method=RequestMethod.GET)
	   @ResponseBody
	   public ModelAndView buscarListaPagosInicio(Model model,HttpServletRequest request) {
		   Usuario pUser=(Usuario)request.getSession().getAttribute("p_usuario");
		   
		   RegistroPagoBo bo=new RegistroPagoBo(); 
		   String fechaHoy=bo.getDate();
		   
		   request.getSession().setAttribute("p_idProveedor", 0);
		   request.getSession().setAttribute("p_idBanco", 0);
		   request.getSession().setAttribute("p_idEstado", 9);
		   request.getSession().setAttribute("p_fechaRegistroIni", fechaHoy);
		   request.getSession().setAttribute("p_fechaRegistroFin", fechaHoy);
		   List<Pago>  lista=bo.listPagos(fechaHoy, pUser);
		   
		   ModelAndView mv = new ModelAndView("registro-pago-tabla");
		   mv.addObject("lista",lista);
		   return mv;
	   }
	   
	   @RequestMapping(path={"/buscar-pagos"},method=RequestMethod.GET)
	   @ResponseBody
	   public ModelAndView buscarListaPagos(Integer idProveedor,Integer idBanco,Integer idEstado,String fechaRegistroIni,String fechaRegistroFin,Model model,HttpServletRequest request) {
		   Usuario pUser=(Usuario)request.getSession().getAttribute("p_usuario");
		   
		   request.getSession().setAttribute("p_idProveedor", idProveedor);
		   request.getSession().setAttribute("p_idBanco", idBanco);
		   request.getSession().setAttribute("p_idEstado", idEstado);
		   request.getSession().setAttribute("p_fechaRegistroIni", fechaRegistroIni);
		   request.getSession().setAttribute("p_fechaRegistroFin", fechaRegistroFin);
		   RegistroPagoBo bo=new RegistroPagoBo(); 
		   List<Pago>  lista=bo.listPagos(idProveedor, idBanco, idEstado, fechaRegistroIni, fechaRegistroFin, pUser);
		   
		   ModelAndView mv = new ModelAndView("registro-pago-tabla");
		   mv.addObject("lista",lista);
		   return mv;
	   }
	   
	   @RequestMapping(path={"/guardar-pago"},method=RequestMethod.GET)
	   @ResponseBody
	   public ModelAndView guardarPago(Integer idProveedor,String fechaRegistro,String nroCheque,Integer idBanco,String detalle,Double importe,Integer idPago,Model model,HttpServletRequest request) {
		   Usuario pUser=(Usuario)request.getSession().getAttribute("p_usuario");
		   
		   RegistroPagoBo bo=new RegistroPagoBo();
		   if(idPago>0){
			   idPago=bo.actualizarPago(idProveedor,fechaRegistro,nroCheque,idBanco,detalle,importe,idPago,pUser);
		   }else{
			   idPago=bo.guardarPago(idProveedor,fechaRegistro,nroCheque,idBanco,detalle,importe,pUser);   
		   }
		   
		   if(idPago>0){
			   bo.actualizaPago(idPago);
		   }
		   
		   Integer p_idProveedor=(Integer)request.getSession().getAttribute("p_idProveedor");
		   Integer p_idBanco=(Integer)request.getSession().getAttribute("p_idBanco");
		   Integer p_idEstado=(Integer)request.getSession().getAttribute("p_idEstado");
		   String p_fechaRegistroIni=(String)request.getSession().getAttribute("p_fechaRegistroIni");
		   String p_fechaRegistroFin=(String)request.getSession().getAttribute("p_fechaRegistroFin");
		   
		   List<Pago>  lista=bo.listPagos(p_idProveedor, p_idBanco, p_idEstado, p_fechaRegistroIni, p_fechaRegistroFin, pUser);
		   
		   ModelAndView mv = new ModelAndView("registro-pago-tabla");
		   mv.addObject("lista",lista);
		   return mv;
	   }
	   
	   
	   @RequestMapping(path={"/eliminar-pago"},method=RequestMethod.GET)
	   @ResponseBody
	   public ModelAndView eliminarPago(Integer idPago,Model model,HttpServletRequest request) {
		   Usuario pUser=(Usuario)request.getSession().getAttribute("p_usuario");
		   
		   RegistroPagoBo bo=new RegistroPagoBo();
		   if(idPago>0){
			   bo.eliminarPago(idPago,pUser);
		   }
		   
		   if(idPago>0){
			   bo.actualizaPago(idPago);
		   }
		   
		   Integer p_idProveedor=(Integer)request.getSession().getAttribute("p_idProveedor");
		   Integer p_idBanco=(Integer)request.getSession().getAttribute("p_idBanco");
		   Integer p_idEstado=(Integer)request.getSession().getAttribute("p_idEstado");
		   String p_fechaRegistroIni=(String)request.getSession().getAttribute("p_fechaRegistroIni");
		   String p_fechaRegistroFin=(String)request.getSession().getAttribute("p_fechaRegistroFin");
		   
		   List<Pago>  lista=bo.listPagos(p_idProveedor, p_idBanco, p_idEstado, p_fechaRegistroIni, p_fechaRegistroFin, pUser);
		   
		   ModelAndView mv = new ModelAndView("registro-pago-tabla");
		   mv.addObject("lista",lista);
		   return mv;
	   }
	   
	   @RequestMapping(value="/get-pago", method=RequestMethod.GET)
		@ResponseBody
		public Pago getPago(Integer idPago,Model model,HttpServletRequest request) {
		   Usuario pUsuario=(Usuario)request.getSession().getAttribute("p_usuario");
		   
		   RegistroPagoBo bo=new RegistroPagoBo(); 
		   Pago pago=bo.getPago(idPago);
		   
		   return pago;
		}

	   
	   /**
	    * FICHAS
	    * @param model
	    * @param request
	    * @return
	    */
	   @RequestMapping(path={"/consulta-pago"},method=RequestMethod.GET)
	   public String validaPago(Model model,HttpServletRequest request) {
		   Usuario pUsuario=(Usuario)request.getSession().getAttribute("p_usuario");
		   if(pUsuario!=null&&pUsuario.getIdUsuario()>0){
			   
			   RegistroPagoBo bo=new RegistroPagoBo();  
			   List<Value> lProveedor=bo.listarProveedor();
			   
			   model.addAttribute("lProveedor", lProveedor);
			   
		       return "consulta-pago";
		   }else{
			   return "login";
		   }
	   }
	   
	   @RequestMapping(path={"/consulta-pagos"},method=RequestMethod.GET)
	   @ResponseBody
	   public ModelAndView consultaListaPagos(Integer idProveedor,Model model,HttpServletRequest request) {
		   Usuario pUser=(Usuario)request.getSession().getAttribute("p_usuario");
		   
		   RegistroPagoBo bo=new RegistroPagoBo(); 
		   List<Pago>  lista=bo.listPagos(idProveedor, pUser);
		   
		   ModelAndView mv = new ModelAndView("consulta-pago-tabla");
		   mv.addObject("lista",lista);
		   return mv;
	   }
}
