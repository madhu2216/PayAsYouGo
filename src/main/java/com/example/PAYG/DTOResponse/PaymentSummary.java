package com.example.PAYG.DTOResponse;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PaymentSummary {
    private Double amountPaid;
    private Double balanceAmt;
}
