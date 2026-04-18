package com.example.Smart.Courier.Management.System.DTO;

import java.util.List;

public class OrderRequestDTO {
    private int customerId;
    private List<PackageDTO>packages;

    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public List<PackageDTO> getPackages() {
        return packages;
    }

    public void setPackages(List<PackageDTO> packages) {
        this.packages = packages;
    }
    public static class PackageDTO {
        private String pickupLocation;
        private String deliveryLocation;  // Can be stored later for delivery tracking
        private String city;

        public String getPickupLocation() {
            return pickupLocation;
        }

        public void setPickupLocation(String pickupLocation) {
            this.pickupLocation = pickupLocation;
        }

        public String getDeliveryLocation() {
            return deliveryLocation;
        }

        public void setDeliveryLocation(String deliveryLocation) {
            this.deliveryLocation = deliveryLocation;
        }

        public String getCity() {
            return city;
        }

        public void setCity(String city) {
            this.city = city;
        }
    }
}
