package com.example.PAYG.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.PAYG.Model.Device;
import com.example.PAYG.Model.DeviceAssignment;

public interface DeviceAssignmentRepository extends JpaRepository<DeviceAssignment, Long>{

    Optional<Device> findByCustomerId(Long customerId);

    @Query("SELECT a FROM DeviceAssignment a JOIN FETCH a.device WHERE a.nextDueDate < :today")
    List<DeviceAssignment> findOverdueWithDevice(@Param("today") LocalDate today);

    @Query(value = "SELECT * FROM device_assignment WHERE customer_id = :customerId", nativeQuery = true)
    DeviceAssignment findCustomerId(Long customerId);
    
}
