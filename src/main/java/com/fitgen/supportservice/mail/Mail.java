package com.fitgen.supportservice.mail;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

@Service
public class Mail {


    @Autowired
    private JavaMailSender send;

    public Mail(JavaMailSender send) {
        this.send = send;
    }

    public void send(String userEmail, String userMessage, String subject) throws MessagingException {
        MimeMessage message = send.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");

        String html = "<html>" +
                "<body style='font-family: Arial, sans-serif; background-color: #f5f7fb; padding: 20px; margin: 0;'>"

                + "<div style='max-width: 600px; margin: auto; background: #ffffff; border-radius: 10px;"
                + "box-shadow: 0 2px 10px rgba(0,0,0,0.1); padding: 30px;'>"

                + "<h2 style='color: #1976d2; text-align:center;'>📩 Nouveau message utilisateur</h2>"

                + "<p style='color:#555;'>Un utilisateur a signalé un problème via le système.</p>"

                + "<div style='background:#f0f4f8; padding: 15px; border-radius: 5px; margin-bottom: 20px;'>"
                + "<p><strong>Email utilisateur :</strong> " + userEmail + "</p>"
                + "</div>"

                + "<h3 style='color:#1976d2;'>Message du problème :</h3>"
                + "<div style='background:#fafafa; border-left:4px solid #1976d2; padding: 15px;"
                + "border-radius: 5px; font-size: 15px; color:#444;'>"
                + userMessage
                + "</div>"

                + "<p style='font-size:13px; color:#888; margin-top:30px;'>"
                + "Veuillez répondre à l’utilisateur dès que possible."
                + "</p>"

                + "<hr style='margin:30px 0; border:0; border-top:1px solid #eee;'/>"

                + "<p style='font-size:11px; color:#aaa; text-align:center;'>"
                + "© 2024 - Support Client | Ce message est automatiquement généré."
                + "</p>"

                + "</div>"
                + "</body>"
                + "</html>";

        // ADMIN EMAIL RECEIVES REPORT
        helper.setTo("bilallaariny01@gmail.com");  // 👉 change to your admin email
        helper.setSubject(subject);
        helper.setText(html, true);

        send.send(message);
        System.out.println("Problem email sent to admin");
    }

    public void sendTokenEmail(String email, String token, String subject,String type) throws MessagingException {
        MimeMessage message = send.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");

        String html ="<html>" +
                "<body style='font-family: Arial, sans-serif; color: #000;'>"
                + "<h2 style='color: #004080;'>Confirmation de votre " + type + "</h2>"
                + "<p>Vous avez demandé la génération d’un nouveau code de sécurité (" + type + ") pour votre compte bancaire.</p>"
                + "<p>Voici votre code de vérification à usage unique :</p>"
                + "<div style='background-color:#004080; padding: 20px; text-align: center; font-size: 24px; font-weight: bold; color:#ffffff; border-radius: 5px;'>"
                + token
                + "</div>"
                + "<p style='margin-top: 20px;'>Ne partagez jamais ce code avec qui que ce soit. La banque ne vous demandera jamais ce code par téléphone ou par e-mail.</p>"
                + "<p>Si vous n’êtes pas à l’origine de cette demande, veuillez contacter immédiatement notre service client.</p>"
                + "<p>Service client : <a href='mailto:bankinho.mybyhi@gmail.com'>bankinho.mybyhi@gmail.com</a></p>"
                + "<p style='margin-top: 30px;'>Merci de faire confiance à <strong>Bankino</strong>.</p>"
                + "</body></html>";


        helper.setTo(email);
        helper.setSubject(subject);
        helper.setText(html, true);

        send.send(message);
        System.out.println("Token email envoyé à " + email);
    }

}