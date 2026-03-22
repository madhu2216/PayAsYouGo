package com.example.PAYG.Controller;

   
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.PAYG.DTOResponse.PaymentSummary;
import com.example.PAYG.Model.Payment;
import com.example.PAYG.Services.PaymentService;

@RestController
@RequestMapping("/payments")
public class PaymentController {

    @Autowired
    private PaymentService paymentService;

    @PostMapping
    public String pay(@RequestParam Long customerId, @RequestParam Double amount) {
        paymentService.makePayment(customerId, amount);
        return "Payment successful";
    }

    @GetMapping("/{customerId}")
    public Page<Payment> get(@PathVariable Long customerId, @RequestParam int page, @RequestParam int size) {
        return paymentService.getPayments(customerId, page, size);
    }

    @GetMapping("/getPaidSummary/{customerId}")
    public PaymentSummary getSummary(@PathVariable("customerId") Long customerId) {
        return paymentService.getPaymentSummary(customerId);
    }
}
