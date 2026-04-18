package com.example.Smart.Courier.Management.System.Repository;

import com.example.Smart.Courier.Management.System.Model.Packages;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PackagesRepository extends JpaRepository<Packages,Integer> {
    @Query(value = "SELECT * FROM packages_tb p WHERE p.tracking_number = :trackingNumber", nativeQuery = true)
    Optional<Packages> findPackageByTrackingNumber(@Param("trackingNumber") String trackingNumber);

}

