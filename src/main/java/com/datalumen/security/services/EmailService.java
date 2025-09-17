package com.datalumen.security.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    @Autowired
    private TemplateEngine templateEngine;

    public void sendWelcomeEmail(String to, String userName, String userLogin) throws MessagingException {
        // Créer le contexte Thymeleaf avec les variables
        Context context = new Context();
        context.setVariable("userName", userName);
        context.setVariable("userLogin", userLogin);

        // Générer le contenu HTML depuis le template
        String htmlContent = templateEngine.process("welcome-email", context);
        // (si ton fichier s’appelle welcome-email.html dans templates/)

        // Créer le message MIME pour HTML
        MimeMessage message = mailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(message, "utf-8");
        helper.setTo(to);
        helper.setSubject("Bienvenue chez nous !");
        helper.setText(htmlContent, true); // true => c'est du HTML
        // helper.setFrom(...) si nécessaire

        mailSender.send(message);
    }
}
