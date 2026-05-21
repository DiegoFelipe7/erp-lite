package com.sofka.erplite.infrastructure.email;

import com.sofka.erplite.domain.models.order.ports.out.OrderConfirmationEmailPort;
import com.sofka.erplite.domain.models.order.vo.OrderId;
import com.sofka.erplite.domain.shared.vo.Email;
import com.sofka.erplite.domain.shared.vo.Money;
import lombok.RequiredArgsConstructor;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class GmailAdapter implements OrderConfirmationEmailPort {
    private final JavaMailSender mailSender;


    @Override
    public void sendMail(Email email, OrderId orderId, String orderNumber, Money money, String customerName, Integer itemsCount) {

    }
}
