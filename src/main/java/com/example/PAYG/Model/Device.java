package com.example.PAYG.Model;


import com.example.PAYG.Enum.DeviceStatus;
import com.example.PAYG.Enum.PaymentPlanType;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Device {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String serialNumber;
    private Double totalCost;

    @Enumerated(EnumType.STRING)
    private PaymentPlanType paymentPlan;

    @Enumerated(EnumType.STRING)
    private DeviceStatus status;

    private Boolean assigned;
}
