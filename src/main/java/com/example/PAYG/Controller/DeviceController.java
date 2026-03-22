package com.example.PAYG.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.PAYG.Enum.DeviceStatus;
import com.example.PAYG.Model.Device;
import com.example.PAYG.Services.DeviceService;

@RestController
@RequestMapping("/devices")
public class DeviceController {
    
    @Autowired
    private DeviceService deviceService;

    @PostMapping
    public ResponseEntity<Device> create(@RequestBody Device device) {
        return ResponseEntity.ok(deviceService.register(device));
    }

    @PostMapping("/{id}/assign")
    public String assign(@PathVariable("id") Long id, @RequestParam Long customerId) {
        deviceService.assignDevice(id, customerId);
        return "Assigned successfully";
    }

    @GetMapping("/{id}/status")
    public DeviceStatus status(@PathVariable("id") Long id) {
        return deviceService.getStatus(id);
    }

    
}
