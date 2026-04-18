package com.example.Smart.Courier.Management.System.Service.Manager;

import com.example.Smart.Courier.Management.System.DTO.AssignPackageDTO;
import com.example.Smart.Courier.Management.System.Enum.Role;
import com.example.Smart.Courier.Management.System.Enum.Status;
import com.example.Smart.Courier.Management.System.Model.DeliveryAssignments;
import com.example.Smart.Courier.Management.System.Model.Packages;
import com.example.Smart.Courier.Management.System.Model.Users;
import com.example.Smart.Courier.Management.System.Repository.DeliveryAssignmentRepository;
import com.example.Smart.Courier.Management.System.Repository.PackagesRepository;
import com.example.Smart.Courier.Management.System.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class AssignPackageService {
    @Autowired
    UserRepository userRepository;
    @Autowired
    PackagesRepository packagesRepository;
    @Autowired
    DeliveryAssignmentRepository deliveryAssignmentRepository;


    public String assignPackagesToAgent(AssignPackageDTO dto) {
        Users agent = userRepository.findById(dto.getAgentId())
                .orElseThrow(() -> new RuntimeException("Agent not found"));

        if (!agent.getRole().equals(Role.DELIVERY_AGENT)) {
            System.out.println("User role: " + agent.getRole());
            throw new RuntimeException("User is not a delivery agent");
        }

        for (Integer packageId : dto.getPackageIds()) {
            Packages pkg = packagesRepository.findById(packageId)
                    .orElseThrow(() -> new RuntimeException("Package not found"));

            pkg.setStatus(Status.IN_TRANSIT);
            packagesRepository.save(pkg);

            DeliveryAssignments assignment = new DeliveryAssignments();
            assignment.setAgent(agent);
            assignment.setPackages(pkg);
            assignment.setAssignedAt(LocalDateTime.now());
            deliveryAssignmentRepository.save(assignment);
        }
        return "Packages assigned successfully";
    }

}
