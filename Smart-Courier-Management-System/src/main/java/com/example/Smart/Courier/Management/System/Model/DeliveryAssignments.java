package com.example.Smart.Courier.Management.System.Model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "delivery_assignment")
public class DeliveryAssignments {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "delivery_assignment_id")
    private int deliveryAssignmentId;

    @ManyToOne
    @JoinColumn(name="agent_id")
    private Users agent;

    @ManyToOne
    @JoinColumn(name="package_id")
    private Packages packages;

    private LocalDateTime assignedAt;

    public int getDeliveryAssignmentId() {
        return deliveryAssignmentId;
    }

    public void setDeliveryAssignmentId(int deliveryAssignmentId) {
        this.deliveryAssignmentId = deliveryAssignmentId;
    }

    public Users getAgent() {
        return agent;
    }

    public void setAgent(Users agent) {
        this.agent = agent;
    }

    public Packages getPackages() {
        return packages;
    }

    public void setPackages(Packages packages) {
        this.packages = packages;
    }

    public LocalDateTime getAssignedAt() {
        return assignedAt;
    }

    public void setAssignedAt(LocalDateTime assignedAt) {
        this.assignedAt = assignedAt;
    }
}
