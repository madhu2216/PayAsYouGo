package com.example.PAYG.Model;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(indexes = {
    @Index(name = "idx_assignment_customer", columnList = "customer_id"),
    @Index(name = "idx_assignment_due_date", columnList = "next_due_date")
})
public class DeviceAssignment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    private Customer customer;

    @OneToOne
    private Device device;

    private LocalDate assignedDate;
    private LocalDate lastPaymentDate;
    private LocalDate nextDueDate;
}
