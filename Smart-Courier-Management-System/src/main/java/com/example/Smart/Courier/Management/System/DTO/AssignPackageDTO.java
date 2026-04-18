package com.example.Smart.Courier.Management.System.DTO;

import java.util.List;

public class AssignPackageDTO {
    private Integer agentId;
    private List<Integer>packageIds;

    public Integer getAgentId() {
        return agentId;
    }

    public void setAgentId(Integer agentId) {
        this.agentId = agentId;
    }

    public List<Integer> getPackageIds() {
        return packageIds;
    }

    public void setPackageIds(List<Integer> packageIds) {
        this.packageIds = packageIds;
    }
}
