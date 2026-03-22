package com.example.PAYG.Services;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.PAYG.Enum.DeviceStatus;
import com.example.PAYG.Enum.PaymentPlanType;
import com.example.PAYG.ExceptionalHandler.CustomerNotFound;
import com.example.PAYG.ExceptionalHandler.DeviceNotFound;
import com.example.PAYG.Model.Customer;
import com.example.PAYG.Model.Device;
import com.example.PAYG.Model.DeviceAssignment;
import com.example.PAYG.Repository.CustomerRepository;
import com.example.PAYG.Repository.DeviceAssignmentRepository;
import com.example.PAYG.Repository.DeviceRepository;

@Service
public class DeviceService {
    
    @Autowired
    private DeviceRepository deviceRepository;
    @Autowired
    private CustomerRepository customerRepository;
    @Autowired
    private DeviceAssignmentRepository deviceAssignmentRepository;

    public Device register(Device device) {
        device.setStatus(DeviceStatus.INACTIVE);
        device.setAssigned(false);
        return deviceRepository.save(device);
    }

    public void assignDevice(Long id, Long customerId) {
        Device device = deviceRepository.findById(id)
                .orElseThrow(() -> new DeviceNotFound("Device Not Found"));

        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new CustomerNotFound("Customer not found"));

        if (device.getAssigned()) {
            throw new RuntimeException("Device already assigned");
        }

        if (deviceAssignmentRepository.findByCustomerId(customerId).isPresent()) {
            throw new RuntimeException("Customer already has a device");
        }

        DeviceAssignment assignment = new DeviceAssignment();
        assignment.setCustomer(customer);
        assignment.setDevice(device);
        assignment.setAssignedDate(LocalDate.now());
        assignment.setLastPaymentDate(LocalDate.now());
        
        if (device.getPaymentPlan() == PaymentPlanType.DAILY) {
            assignment.setNextDueDate(LocalDate.now().plusDays(1));
        } else {
            assignment.setNextDueDate(LocalDate.now().plusWeeks(1));
        }

        device.setAssigned(true);
        device.setStatus(DeviceStatus.ACTIVE);

        deviceAssignmentRepository.save(assignment);
        deviceRepository.save(device);
    }

    public DeviceStatus getStatus(Long id) {
            return deviceRepository.findById(id)
                .map(Device::getStatus)
                .orElseThrow(() -> new DeviceNotFound("Device not found"));
    }
    
}
