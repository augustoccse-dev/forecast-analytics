package com.delfines.sendmail;

import java.util.Properties;

import javax.mail.Message;
import javax.mail.MessagingException;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;

public class SendEmail {

	public static void sendEmailLead(String toList,String ccList,String subject,String text) 
    {
        /***** CHANGE THESE FOUR VARIABLE VALUES TO REFLECT YOUR ENVIRONMENT ******/
        String user = "alert@losdelfineshotel.com.pe";   
        String password = "H0t3l123-.,"; 

        String fromAddress = "alert@losdelfineshotel.com.pe"; 
                
        // Create a mail session
        Properties properties = new Properties();
        properties.put("mail.transport.protocol", "smtp");
        properties.put("mail.smtp.host", "10.0.0.253");
        properties.put("mail.smtp.port", "25");
        properties.put("mail.smtp.username", user);
        properties.put("mail.smtp.password", password);
        Session session = Session.getDefaultInstance(properties, null);

        try 
        {
        	InternetAddress[] myToList = InternetAddress.parse(toList);
        	InternetAddress[] myCcList = InternetAddress.parse(ccList);
        	
        	Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(fromAddress));
        	message.setRecipients(Message.RecipientType.TO, myToList);
            message.addRecipients(Message.RecipientType.CC, myCcList);
            message.setSubject(subject);
            message.setText(text);
            Transport.send(message);
        }
        catch (MessagingException e) 
        {
            e.printStackTrace();
        }
    }
	
}
