package in.anubhavspring.journalApp.service;

import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;


@SpringBootTest
public class EmailServiceTest {

    @Autowired
    private EmailService emailService;

//    @Test
//    public void testSendEmail() {
//        emailService.sendMail("anubhavbiswas25@gmail.com","Java mail test","Java mail test");
//    }

//    mock it with mockito rather than hardcoding it
    @MockitoBean
    private JavaMailSender mailSender;

    @Test
    public void testSendEmail(){
        emailService.sendMail("test@example.com","Subject","Body");

        ArgumentCaptor<SimpleMailMessage> captor = ArgumentCaptor.forClass(SimpleMailMessage.class);//to catch the mails send out from this class
        verify(mailSender).send(captor.capture());//verify whether the mail was sent from the mailSender or not
//        checking the mail to , subject and body
        assertEquals("test@example.com",captor.getValue().getTo()[0]);
        assertEquals("Subject",captor.getValue().getSubject());
        assertEquals("Body",captor.getValue().getText());
    }
}
