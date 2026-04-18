package com.example.Smart.Courier.Management.System.Controller;

import com.example.Smart.Courier.Management.System.DTO.AgentMonitoringDTO;
import com.example.Smart.Courier.Management.System.DTO.AssignPackageDTO;
import com.example.Smart.Courier.Management.System.Service.Manager.AssignPackageService;
import com.example.Smart.Courier.Management.System.Service.Manager.MonitorAgentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("manager")
@PreAuthorize("hasRole('MANAGER')")
public class ManagerController {
    @Autowired
    AssignPackageService assignPackagesToAgent;
    @Autowired
    MonitorAgentService monitorAgentService;
    @PostMapping("/assign-packages")
    public ResponseEntity<?> assignPackages(@RequestBody AssignPackageDTO request) {
        String response = assignPackagesToAgent.assignPackagesToAgent(request);
        return ResponseEntity.ok(response);
    }
    @GetMapping("/monitor-agent/{agentId}")
    public ResponseEntity<AgentMonitoringDTO> monitorAgent(@PathVariable Integer agentId) {
        AgentMonitoringDTO dto = monitorAgentService.monitorAgentStatus(agentId);
        return ResponseEntity.ok(dto);
    }
}
