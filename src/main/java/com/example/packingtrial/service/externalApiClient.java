package com.example.packingtrial.service;

import org.springframework.stereotype.Component;

@Component
public class ExternalApiClient {

    public double getCarrierRate(String carrierName, String origin, String destination, int volumeEstimate) {
        // return a mocked dynamic rate based on simple heuristic
        if ("UPS".equalsIgnoreCase(carrierName)) return 10.0 + volumeEstimate * 0.5;
        if ("FEDEX".equalsIgnoreCase(carrierName)) return 12.0 + volumeEstimate * 0.45;
        return 15.0;
    }

    public String fetchCin7Inventory(String sku) {
        // return a placeholder inventory string — in production call Cin7 API with stored credentials
        return "TRIAL_INVENTORY_PLACEHOLDER";
    }
}
