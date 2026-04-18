package com.example.Smart.Courier.Management.System.Repository;

import com.example.Smart.Courier.Management.System.Model.DeliveryAssignments;
import com.example.Smart.Courier.Management.System.Model.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface DeliveryAssignmentRepository extends JpaRepository<DeliveryAssignments,Integer> {
    List<DeliveryAssignments> findByAgent(Users agent);
}
