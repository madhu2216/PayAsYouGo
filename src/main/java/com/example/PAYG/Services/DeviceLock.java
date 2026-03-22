package com.example.PAYG.Services;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import com.example.PAYG.Enum.DeviceStatus;
import com.example.PAYG.Model.Device;
import com.example.PAYG.Model.DeviceAssignment;
import com.example.PAYG.Repository.DeviceAssignmentRepository;
import com.example.PAYG.Repository.DeviceRepository;

@Service
public class DeviceLock {
    
    @Autowired
    private DeviceAssignmentRepository assignmentRepository;

    @Autowired
    private DeviceRepository deviceRepository;

    private static final int GRACE_DAYS = 2; 

    @Scheduled(cron = "0 0 0 * * ?") 
    public void checkAndLockDevices() {

        List<DeviceAssignment> assignments = assignmentRepository.findOverdueWithDevice(LocalDate.now());

        for (DeviceAssignment assignment : assignments) {

            if (LocalDate.now().isAfter(assignment.getNextDueDate().plusDays(GRACE_DAYS))) {

                Device device = assignment.getDevice();

                if (device.getStatus() != DeviceStatus.LOCKED) {
                    device.setStatus(DeviceStatus.LOCKED);
                    deviceRepository.save(device);
                }
            }
        }
    }
}
