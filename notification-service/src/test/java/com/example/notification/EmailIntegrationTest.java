package com.example.notification;

import javax.mail.internet.MimeMessage;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.web.server.LocalServerPort;

import com.icegreen.greenmail.util.GreenMail;
import com.icegreen.greenmail.util.ServerSetup;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT,
        properties = "spring.mail.port=3025")
public class EmailIntegrationTest {

    @LocalServerPort
    private int port;

    @Autowired
    private TestRestTemplate restTemplate;

    private GreenMail greenMail;

    @BeforeEach
    public void setUp() {
        greenMail = new GreenMail(new ServerSetup(3025, "localhost", "smtp"));
        greenMail.start();
    }

    @AfterEach
    public void tearDown() {
        greenMail.stop();
    }

    @Test
    public void testCreateSendsEmail() throws Exception {
        String result = restTemplate.postForObject(
                "http://localhost:" + port + "/api/notifications?operation=CREATE&email=test@mail.com",
                null, String.class);

        assertEquals("Письмо отправлено", result);
        greenMail.waitForIncomingEmail(5000, 1);

        MimeMessage[] messages = greenMail.getReceivedMessages();
        assertEquals(1, messages.length);
        assertEquals("test@mail.com", messages[0].getAllRecipients()[0].toString());
        assertTrue(messages[0].getSubject().contains("Уведомление"));
    }

    @Test
    public void testDeleteSendsEmail() throws Exception {
        String result = restTemplate.postForObject(
                "http://localhost:" + port + "/api/notifications?operation=DELETE&email=delete@mail.com",
                null, String.class);

        assertEquals("Письмо отправлено", result);
        greenMail.waitForIncomingEmail(5000, 1);

        MimeMessage[] messages = greenMail.getReceivedMessages();
        assertEquals(1, messages.length);
        assertEquals("delete@mail.com", messages[0].getAllRecipients()[0].toString());
    }
}