package com.mobile.framework.utils;

import java.util.Properties;

import com.mobile.framework.config.ConfigManager;
import com.mobile.framework.config.ExecutionContext;

import jakarta.mail.Authenticator;
import jakarta.mail.Message;
import jakarta.mail.Multipart;
import jakarta.mail.PasswordAuthentication;
import jakarta.mail.Session;
import jakarta.mail.Transport;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeBodyPart;
import jakarta.mail.internet.MimeMessage;
import jakarta.mail.internet.MimeMultipart;

public class MailUtils {

    public static void sendExecutionEmail() {
        try {
            Properties props = new Properties();
            props.put("mail.smtp.auth", "true");
            props.put("mail.smtp.starttls.enable", "true");
            props.put("mail.smtp.host", ConfigManager.getEmail("mail.smtp.host"));
            props.put("mail.smtp.port", ConfigManager.getEmail("mail.smtp.port"));

            Session session = Session.getInstance(props, new Authenticator() {
                @Override
                protected PasswordAuthentication getPasswordAuthentication() {
                    return new PasswordAuthentication(
                            ConfigManager.getEmail("mail.username"),
                            ConfigManager.getEmail("mail.password")
                    );
                }
            });

            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(ConfigManager.getEmail("mail.from")));
            message.setRecipients(Message.RecipientType.TO,
                    InternetAddress.parse(ConfigManager.getEmail("mail.to")));
            message.setSubject(ConfigManager.getEmail("mail.subject") + " - " + ExecutionContext.getTimestamp());

            MimeBodyPart bodyPart = new MimeBodyPart();
            bodyPart.setText("Se adjunta el reporte HTML de la ejecución.");

            MimeBodyPart attachmentPart = new MimeBodyPart();
            attachmentPart.attachFile(ExecutionContext.getHtmlReportPath().toFile());

            Multipart multipart = new MimeMultipart();
            multipart.addBodyPart(bodyPart);
            multipart.addBodyPart(attachmentPart);

            message.setContent(multipart);
            Transport.send(message);

        } catch (Exception e) {
            throw new RuntimeException("No se pudo enviar el correo", e);
        }
    }
}