package com.example.PAYG.ExternalCall;

import java.util.UUID;

import org.springframework.stereotype.Service;

import com.example.PAYG.DTOResponse.PaymentGatewayResponse;

@Service
public class MobileExternalCall {
    
    public PaymentGatewayResponse processPayment(Long customerId, Double amount) {

        try {
            Thread.sleep(300);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        PaymentGatewayResponse response = new PaymentGatewayResponse();
        response.setStatus("SUCCESS");
        response.setTransactionId(UUID.randomUUID().toString());

        return response;
    }
}
