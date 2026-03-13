package com.delfines.spring.controller;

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

/**
 * @author imssbora
 */
@Controller
public class UsuarioController {
   
   @RequestMapping(path={"/login-usuario"},method=RequestMethod.GET)
   @ResponseBody
   public String loginUsuario(String username,String passwd,Model model,HttpServletRequest request) throws Exception {
	   UsuarioBo usuarioBo=new UsuarioBo();
	   String target="index";
	   Integer pk=usuarioBo.validaUsuario(username, passwd);
	   Usuario usuario=null;
	   if(pk>0){
		   usuario=usuarioBo.loginUsuario(pk);   
	   }

	   if(usuario!=null&&usuario.getIdUsuario()>0){
		   request.getSession().setAttribute("p_usuario",usuario);
		   
		   Integer idPerfil=usuario.getIdPerfil();
		   if(idPerfil==Constante.PERFIL_REGISTRA){
			   target="registro-cheque";
		   }else if(idPerfil==Constante.PERFIL_VISUALIZA_CHEQUE_PARA_PAGO){
			   target="registro-cheque";
		   }else{
			   target="index";
		   }
	   }else{
		   request.getSession().setAttribute("p_usuario",new Usuario());
		   target="login";
		   throw new Exception("Usuario no registrado o Password incorrecto!");
	   }
       return target;
   }
   
   
   @RequestMapping(path={"/change-pwd"},method=RequestMethod.GET)
   public String changePwd(Model model,HttpServletRequest request) {
	   Usuario pUsuario=(Usuario)request.getSession().getAttribute("p_usuario");
	   if(pUsuario!=null&&pUsuario.getIdUsuario()>0){
	       return "change-pwd";
	   }else{
		   return "login";
	   }
   }
   
   @RequestMapping(path={"/guardar-change"},method=RequestMethod.GET)
   @ResponseBody
   public String guardarChange(Integer idUsuario,String password1,String password2,Model model,HttpServletRequest request) {
	   Usuario pUsuario=(Usuario)request.getSession().getAttribute("p_usuario");
	   String target="inicio";
	   if(pUsuario!=null&&pUsuario.getIdUsuario()>0){
		   UsuarioBo bo=new UsuarioBo();
		   bo.changePwd(pUsuario.getUsername(), password1);
		   
		   Integer idPerfil=pUsuario.getIdPerfil();
		   if(idPerfil==Constante.PERFIL_REGISTRA){
			   target="registro-pago";
		   }else if(idPerfil==Constante.PERFIL_VALIDA){
			   target="valida-pagos";
		   }else if(idPerfil==Constante.PERFIL_APRUEBA){
			   target="aprueba-pagos";
		   }else{
			   target="inicio";
		   }
		   
	   }
	   return target;
   }
   
   @RequestMapping(path={"/salir-change"},method=RequestMethod.GET)
   @ResponseBody
   public String salirChange(Integer idUsuario,String password1,String password2,Model model,HttpServletRequest request) {
	   Usuario pUsuario=(Usuario)request.getSession().getAttribute("p_usuario");
	   String target="inicio";
	   if(pUsuario!=null&&pUsuario.getIdUsuario()>0){
		   Integer idPerfil=pUsuario.getIdPerfil();
		   if(idPerfil==Constante.PERFIL_REGISTRA){
			   target="registro-pago";
		   }else if(idPerfil==Constante.PERFIL_VALIDA){
			   target="valida-pagos";
		   }else if(idPerfil==Constante.PERFIL_APRUEBA){
			   target="aprueba-pagos";
		   }else{
			   target="inicio";
		   }
		   
	   }
	   return target;
   }
   
   
}
