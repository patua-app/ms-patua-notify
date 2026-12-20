package com.patua.notify.adapters.out.mail;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Component;

@Component
public class SmtpMailAdapter {

    private final JavaMailSender mailSender;
    private final String from;

    public SmtpMailAdapter(
            JavaMailSender mailSender,
            @Value("${patua.mail.from:no-reply@patua.local}") String from) {
        this.mailSender = mailSender;
        this.from = from;
    }

    public void sendPlainText(String to, String subject, String body) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom(from);
        message.setTo(to);
        message.setSubject(subject);
        message.setText(body);
        mailSender.send(message);
    }
}
