package com.example.packingtrial.service;

import com.example.packingtrial.model.Order;
import com.example.packingtrial.model.Product;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class PackingOptimizerService {

    // TRIAL: This is a stub demonstrating the flow. Real implementation must include product dimensions and OptaPlanner domain classes.
    public Map<String,Object> optimizePacking(Order order) {
        // produce a mock packing recommendation without real dimensions
        Map<String,Object> result = new HashMap<>();
        result.put("orderId", order.getOrderId());
        int totalItems = order.getProducts().stream().mapToInt(Product::getQuantity).sum();
        result.put("estimatedBoxes", Math.max(1, (totalItems + 4) / 5)); 
        result.put("packingEfficiencyImprovementPercent", 20); 
        result.put("note", "Dimensions hidden in this version; use solverConfig.xml and real Product size fields in production.");
        return result;
    }
}
