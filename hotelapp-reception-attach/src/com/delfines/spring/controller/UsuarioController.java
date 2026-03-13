package com.delfines.spring.controller;

import java.net.MalformedURLException;
import java.net.URL;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.delfines.Constante;
import com.delfines.business.UsuarioBo;
import com.delfines.sendmail.SendEmail;
import com.delfines.vo.Usuario;

/**
 * @author imssbora
 */
@Controller
public class UsuarioController {
   
	@RequestMapping(path={"/login-usuario"},method=RequestMethod.GET)
    public ModelAndView loginUsuario(String username,String passwd,Model model,HttpServletRequest request) {
		UsuarioBo usuarioBo=new UsuarioBo(); 
	    Usuario usuario=usuarioBo.loginUsuario(username,passwd);

	    ModelAndView mav = new ModelAndView();
	    
	    if(usuario!=null&&usuario.getIdUsuario()>0){
		   request.getSession().setAttribute("p_usuario",usuario);
		   mav.setViewName("arrivals");
	       mav.addObject("done", "1");
	    }else{
		   request.getSession().removeAttribute("p_usuario");
		   mav.setViewName("login");
	       mav.addObject("done", "0");
	    }
        return mav;
   }
   
   public String getURLBase(HttpServletRequest request) throws MalformedURLException {
	    URL requestURL = new URL(request.getRequestURL().toString());
	    String port = requestURL.getPort() == -1 ? "" : ":" + requestURL.getPort();
	    return requestURL.getProtocol() + "://" + requestURL.getHost() + port;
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
   public String guardarChange(Integer idUsuario,String password1,String password2,Model model,HttpServletRequest request)throws Exception {
	   Usuario pUsuario=(Usuario)request.getSession().getAttribute("p_usuario");
	   String target="inicio";
	   Integer updated=Constante.ID_INICIAL;
	   if(pUsuario!=null&&pUsuario.getIdUsuario()>0){
		   UsuarioBo bo=new UsuarioBo();
		   updated=bo.changePwd(pUsuario.getUsername(), password1);
		   if(updated>0){
			   target="rooms";
		   }else{
			   throw new Exception("No se realizó el cambio del Password!");
		   }
	   }
	   return target;
   }
   
   @RequestMapping(path={"/salir-change"},method=RequestMethod.GET)
   @ResponseBody
   public String salirChange(Integer idUsuario,String password1,String password2,Model model,HttpServletRequest request) {
	   Usuario pUsuario=(Usuario)request.getSession().getAttribute("p_usuario");
	   String target="/";
	   if(pUsuario!=null&&pUsuario.getIdUsuario()>0){
		   request.getSession().removeAttribute("p_usuario");
		   target="/";
	   }
	   return target;
   }
   
}
