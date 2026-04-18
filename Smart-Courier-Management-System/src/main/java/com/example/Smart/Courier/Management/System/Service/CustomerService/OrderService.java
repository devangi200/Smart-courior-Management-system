package com.example.Smart.Courier.Management.System.Service.CustomerService;

import com.example.Smart.Courier.Management.System.DTO.OrderRequestDTO;
import com.example.Smart.Courier.Management.System.DTO.TrackPackageDTO;
import com.example.Smart.Courier.Management.System.Enum.Status;
import com.example.Smart.Courier.Management.System.Model.Locations;
import com.example.Smart.Courier.Management.System.Model.Orders;
import com.example.Smart.Courier.Management.System.Model.Packages;
import com.example.Smart.Courier.Management.System.Model.Users;
import com.example.Smart.Courier.Management.System.Repository.OrderRepository;
import com.example.Smart.Courier.Management.System.Repository.PackagesRepository;
import com.example.Smart.Courier.Management.System.Repository.UserRepository;
import com.mysql.cj.x.protobuf.MysqlxDatatypes;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class OrderService {
    @Autowired
    UserRepository userRepository;
    @Autowired
    OrderRepository orderRepository;
    @Autowired
    PackagesRepository packagesRepository;

    public Orders placeOrder(OrderRequestDTO orderRequestDTO) {
        Users customer = userRepository.findById(orderRequestDTO.getCustomerId()).orElseThrow(() -> new RuntimeException("Customer not found"));
        Orders orders = new Orders();
        orders.setCustomer(customer);
        orders.setOrderTime(LocalDateTime.now());
        orders.setStatus(Status.PLACED);
        String generatedOrderNumber = "ORD" + System.currentTimeMillis();
        orders.setOrderNumber(generatedOrderNumber);
        orderRepository.save(orders);

        List<Packages> packagesList = new ArrayList<>();
        for (OrderRequestDTO.PackageDTO packageDTO : orderRequestDTO.getPackages()) {
            Packages pkg = new Packages();
            pkg.setTrackingNumber("TRK" + System.currentTimeMillis() + (int) (Math.random() * 1000));
            pkg.setStatus(Status.PLACED);
            pkg.setOrders(orders);


            // 4. Create pickup location
            Locations pickupLocation = new Locations();
            pickupLocation.setAddress(packageDTO.getPickupLocation());
            pickupLocation.setCity(packageDTO.getCity());
            pickupLocation.setTimestamp(LocalDateTime.now());
            pickupLocation.setPackages(pkg);
            pkg.setLocations(pickupLocation);
            packagesList.add(pkg);

        }
        orders.setPackagesList(packagesList);
        orderRepository.save(orders);
        return orders;

    }
    public TrackPackageDTO trackOrder(MysqlxDatatypes.Scalar.String trackingNumber) {
        Packages pkg = packagesRepository.findPackageByTrackingNumber(trackingNumber)
                .orElseThrow(() -> new RuntimeException("Package not found"));

        Locations location = pkg.getLocations();

        TrackPackageDTO response = new TrackPackageDTO();
        response.setTrackingNumber(pkg.getTrackingNumber());
        response.setStatus(pkg.getStatus());
        response.setPickupLocation(location.getAddress());
        response.setCurrentCity(location.getCity());
        response.setLastUpdated(location.getTimestamp());

        return response;
    }

}
