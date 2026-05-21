package com.sofka.erplite.domain.models.order.ports.out;

import com.sofka.erplite.domain.models.order.vo.OrderId;
import com.sofka.erplite.domain.shared.vo.Email;
import com.sofka.erplite.domain.shared.vo.Money;

public interface OrderConfirmationEmailPort {
    void sendMail(
            Email email,
            OrderId orderId,
            String orderNumber,
            Money money,
            String customerName,
            Integer itemsCount
    );
}
