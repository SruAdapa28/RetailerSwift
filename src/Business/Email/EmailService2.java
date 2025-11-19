/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Business.Email;

import java.util.*;
import javax.mail.*;
import javax.mail.internet.*;
import javax.activation.*;

/**
 *
 * @author srujanaadapa
 */
public class EmailService2 {
      // Recipient's email ID needs to be mentioned.
      String from = "adapachinnu28@gmail.com";

      // Sender's email ID needs to be mentioned
      String to = "adapachinnu28@gmail.com";
      String password ="nyzjcvvczkohlpyg";

      // Assuming you are sending email from localhost
      String host = "smtp.gmail.com";

      // Get system properties
      Properties props ;
      
    
      
    public EmailService2() {

        props = new Properties();
        props.put("mail.smtp.host", "smtp.gmail.com"); //SMTP Host
        props.put("mail.smtp.port", "587"); //TLS Port
        props.put("mail.smtp.auth", "true"); //enable authentication
        props.put("mail.smtp.starttls.enable", "true"); //enable STARTTLS
        props.setProperty("mail.smtp.ssl.trust", "smtp.gmail.com");


    }
    
    public void sendMail() throws Exception {
      //Session session = Session.getDefaultInstance(props);
      
        Session session = Session.getInstance(props, new javax.mail.Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(from, password);
            }
        });
         MimeMessage message = new MimeMessage(session);

         // Set From: header field of the header.
         message.setFrom(new InternetAddress(from));

         // Set To: header field of the header.
         message.addRecipient(Message.RecipientType.TO, new InternetAddress(to));

         // Set Subject: header field
         message.setSubject("Customer Registration");

         // Now set the actual message
         message.setText("Customer Registration Successful!!");

         // Send message
         Transport.send(message);
         System.out.println("Sent message successfully....");


        }
}
