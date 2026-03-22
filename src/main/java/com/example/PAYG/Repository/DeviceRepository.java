package com.example.PAYG.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.PAYG.Model.Device;

public interface DeviceRepository extends JpaRepository<Device, Long>{
    
}
