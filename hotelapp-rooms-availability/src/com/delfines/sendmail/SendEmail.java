package com.delfines.sendmail;

import java.util.Properties;

import javax.mail.Message;
import javax.mail.MessagingException;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;

public class SendEmail {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String destinatario =  "cchaucca@losdelfineshotel.com.pe"; //cchaucca@losdelfineshotel.com.pe
	    String asunto = "Correo de prueba enviado desde Java3";
	    String cuerpo = "Esta es una prueba de correo...3";

	    sendEmailLead(destinatario,destinatario, asunto, cuerpo);
	}
	
	public static void sendEmailLead(String toList,String ccList,String subject,String text) 
    {
		String remiteGmail = "losdelfineshotel.pe@gmail.com";  //Para la dirección nomcuenta@gmail.com
		//String claveGmail = "-.,Delf1n5sz";  //Para la dirección nomcuenta@gmail.com
		String claveGmail = "aeaqqdlvwiqyzhdw";
		System.out.println("from ....."+remiteGmail);
	    Properties props = System.getProperties();
	    props.put("mail.smtp.host", "smtp.gmail.com");  //El servidor SMTP de Google
	    props.put("mail.smtp.user", remiteGmail);
	    props.put("mail.smtp.clave", claveGmail);    //La clave de la cuenta
	    props.put("mail.smtp.auth", "true");    //Usar autenticación mediante usuario y clave
	    props.put("mail.smtp.starttls.enable", "true"); //Para conectar de manera segura al servidor SMTP
	    props.put("mail.smtp.port", "587"); //El puerto SMTP seguro de Google
        
        Session session = Session.getDefaultInstance(props, null);
        try 
        {
        	InternetAddress[] myToList = InternetAddress.parse(toList);
        	InternetAddress[] myCcList = InternetAddress.parse(ccList);
        	
        	Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(remiteGmail));
        	message.setRecipients(Message.RecipientType.TO, myToList);
            message.addRecipients(Message.RecipientType.CC, myCcList);
            message.setSubject(subject);
            //message.setText(text);
            message.setContent(text, "text/html");
            
            Transport transport = session.getTransport("smtp");
	        transport.connect("smtp.gmail.com", remiteGmail, claveGmail);
	        transport.sendMessage(message, message.getAllRecipients());
	        transport.close();
	        System.out.println("send mail");
        }
        catch (MessagingException e) 
        {
            e.printStackTrace();
        }
    }
    
	/*
	public static void sendEmailAlert(String toList,String ccList,String subject,String text) 
    {
		String remiteGmail = "alert@losdelfineshotel.com.pe";  //Para la dirección nomcuenta@gmail.com
		String claveGmail = "H0t3l123-.,";
		System.out.println("from ....."+remiteGmail);
	    Properties props = System.getProperties();
	    //props.put("mail.smtp.host", "10.0.0.253");  //El servidor SMTP de Google
	    props.put("mail.smtp.host", "200.48.248.82");  //El servidor SMTP de Google
	    props.put("mail.smtp.user", remiteGmail);
	    props.put("mail.smtp.clave", claveGmail);    //La clave de la cuenta
	    props.put("mail.smtp.auth", "false");    //Usar autenticación mediante usuario y clave
	    props.put("mail.smtp.starttls.enable", "false"); //Para conectar de manera segura al servidor SMTP
	    props.put("mail.smtp.port", "25"); //El puerto SMTP seguro de Google
        
        Session session = Session.getDefaultInstance(props, null);
        try 
        {
        	InternetAddress[] myToList = InternetAddress.parse(toList);
        	InternetAddress[] myCcList = InternetAddress.parse(ccList);
        	
        	Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(remiteGmail));
        	message.setRecipients(Message.RecipientType.TO, myToList);
            message.addRecipients(Message.RecipientType.CC, myCcList);
            message.setSubject(subject);
            message.setText(text);
            
            Transport transport = session.getTransport("smtp");
	        transport.connect("10.0.0.253", remiteGmail, claveGmail);
	        transport.sendMessage(message, message.getAllRecipients());
	        transport.close();
	        System.out.println("send mail");
        }
        catch (MessagingException e) 
        {
            e.printStackTrace();
        }
    }
	*/
	
}
