package com.example.Smart.Courier.Management.System.Service.Manager;

import com.example.Smart.Courier.Management.System.DTO.AgentMonitoringDTO;
import com.example.Smart.Courier.Management.System.Enum.Role;
import com.example.Smart.Courier.Management.System.Enum.Status;
import com.example.Smart.Courier.Management.System.Model.DeliveryAssignments;
import com.example.Smart.Courier.Management.System.Model.Users;
import com.example.Smart.Courier.Management.System.Repository.DeliveryAssignmentRepository;
import com.example.Smart.Courier.Management.System.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MonitorAgentService {
    @Autowired
    UserRepository userRepository;
    @Autowired
    DeliveryAssignmentRepository deliveryAssignmentRepository;
    public AgentMonitoringDTO monitorAgentStatus(Integer agentId) {

        Users agent = userRepository.findById(agentId)
                .orElseThrow(() -> new RuntimeException("Agent not found"));

        if (!agent.getRole().equals(Role.DELIVERY_AGENT)) {
            throw new RuntimeException("User is not a delivery agent");
        }

        List<DeliveryAssignments> assignments = deliveryAssignmentRepository.findByAgent(agent);

        int completed = 0;
        int inProgress = 0;

        for (DeliveryAssignments assignment : assignments) {
            Status status = assignment.getPackages().getStatus();
            if (status.equals(Status.DELIVERED)) {
                completed++;
            } else if (status.equals(Status.IN_TRANSIT)) {
                inProgress++;
            }
        }
        AgentMonitoringDTO dto = new AgentMonitoringDTO();
        dto.setAgentId(agent.getUserId());
        dto.setAgentName(agent.getUserName());
        dto.setTotalAssignments(assignments.size());
        dto.setCompletedDeliveries(completed);
        dto.setInProgressDeliveries(inProgress);

        return dto;
    }
}
