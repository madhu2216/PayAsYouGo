package com.example.PAYG.Services;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.example.PAYG.DTOResponse.PaymentGatewayResponse;
import com.example.PAYG.DTOResponse.PaymentSummary;
import com.example.PAYG.Enum.DeviceStatus;
import com.example.PAYG.Enum.PaymentPlanType;
import com.example.PAYG.ExternalCall.MobileExternalCall;
import com.example.PAYG.Model.Device;
import com.example.PAYG.Model.DeviceAssignment;
import com.example.PAYG.Model.Payment;
import com.example.PAYG.Repository.DeviceAssignmentRepository;
import com.example.PAYG.Repository.DeviceRepository;
import com.example.PAYG.Repository.PaymentRepositry;

@Service
public class PaymentService {

    @Autowired
    private MobileExternalCall mobileExternalCall;
    @Autowired
    private PaymentRepositry paymentRepository;
    @Autowired
    private DeviceAssignmentRepository deviceAssignmentRepository;
    @Autowired 
    private DeviceRepository deviceRepository;

    public String makePayment(Long customerId, Double amount) {

        DeviceAssignment assignment = deviceAssignmentRepository.findCustomerId(customerId);

        PaymentGatewayResponse response = mobileExternalCall.processPayment(customerId, amount);

        if (!"SUCCESS".equals(response.getStatus())) {
            throw new RuntimeException("Payment failed");
        }

        Payment payment = new Payment();
        payment.setCustomer(assignment.getCustomer());
        payment.setAmount(amount);
        payment.setPaymentDate(LocalDate.now());

        paymentRepository.save(payment);

        assignment.setLastPaymentDate(LocalDate.now());

        if (assignment.getDevice().getPaymentPlan() == PaymentPlanType.DAILY) {
            assignment.setNextDueDate(LocalDate.now().plusDays(1));
        } else {
            assignment.setNextDueDate(LocalDate.now().plusWeeks(1));
        }

        deviceAssignmentRepository.save(assignment);

        Device device = assignment.getDevice();
        device.setStatus(DeviceStatus.ACTIVE);
        deviceRepository.save(device);

        return "Payment successful";
    }

    public Page<Payment> getPayments(Long customerId, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return paymentRepository.findByCustomerId(customerId, pageable);
    }

	public PaymentSummary getPaymentSummary(Long customerId) {
		Double totalPaid = paymentRepository.getTotalPaid(customerId); //totalpaidamt
        DeviceAssignment assignment = deviceAssignmentRepository.findCustomerId(customerId);

        Double totalCost = assignment.getDevice().getTotalCost();
        Double remaining = totalCost - totalPaid;
        PaymentSummary paymentSummary = new PaymentSummary();
        paymentSummary.setAmountPaid(totalPaid);
        paymentSummary.setBalanceAmt(remaining);
        return paymentSummary;
	}
    
}
