package org.example.service;

import org.example.entity.PurchaseOrder;
import org.springframework.mail.MailException;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import java.util.logging.Level;
import java.util.logging.Logger;

@Service
public class OrderEmailService {

    private static final Logger LOGGER = Logger.getLogger(OrderEmailService.class.getName());

    private final JavaMailSender mailSender;

    public OrderEmailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    public void sendOrderCreated(PurchaseOrder order) {
        String recipient = order.getProduct().getSupplierEmail();
        if (recipient == null || recipient.isBlank()) {
            LOGGER.warning("Order " + order.getId() + " was created, but the supplier email is missing.");
            return;
        }

        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");
            helper.setTo(recipient);
            helper.setSubject("New purchase order " + order.getExternalorderNumber());
            helper.setText(
                    "Purchase order created:\n\n"
                            + "Order number: " + order.getExternalorderNumber() + "\n"
                            + "Product: " + order.getProduct().getName() + "\n"
                            + "Quantity: " + order.getQuantity() + "\n"
                            + "Order date: " + order.getOrderDate() + "\n",
                    false
            );
            mailSender.send(message);
        } catch (MessagingException | MailException e) {
            LOGGER.log(Level.WARNING, "Could not send email for order " + order.getId(), e);
        }
    }
}
