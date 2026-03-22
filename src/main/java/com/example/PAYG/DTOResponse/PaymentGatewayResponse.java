package com.example.PAYG.DTOResponse;

import lombok.Data;

@Data
public class PaymentGatewayResponse  {
    private String status;
    private String transactionId;
}
