package com.example.Smart.Courier.Management.System.DTO;

public class AgentMonitoringDTO {
    private Integer agentId;
    private String agentName;
    private int totalAssignments;
    private long completedDeliveries;
    private long inProgressDeliveries;

    public Integer getAgentId() {
        return agentId;
    }

    public void setAgentId(Integer agentId) {
        this.agentId = agentId;
    }

    public String getAgentName() {
        return agentName;
    }

    public void setAgentName(String agentName) {
        this.agentName = agentName;
    }

    public int getTotalAssignments() {
        return totalAssignments;
    }

    public void setTotalAssignments(int totalAssignments) {
        this.totalAssignments = totalAssignments;
    }

    public long getCompletedDeliveries() {
        return completedDeliveries;
    }

    public void setCompletedDeliveries(long completedDeliveries) {
        this.completedDeliveries = completedDeliveries;
    }

    public long getInProgressDeliveries() {
        return inProgressDeliveries;
    }

    public void setInProgressDeliveries(long inProgressDeliveries) {
        this.inProgressDeliveries = inProgressDeliveries;
    }
}
