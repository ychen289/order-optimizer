package com.example.packingtrial.controller;

import com.example.packingtrial.model.Order;
import com.example.packingtrial.service.ExternalApiClient;
import com.example.packingtrial.service.PackingOptimizerService;
import com.example.packingtrial.service.RecommenderService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class ApiController {

    private final PackingOptimizerService optimizer;
    private final RecommenderService recommender;
    private final ExternalApiClient externalApiClient;

    @Value("${OPENAI_API_KEY:REPLACE_WITH_YOUR_KEY}")
    private String openaiKey;

    public ApiController(PackingOptimizerService optimizer, RecommenderService recommender, ExternalApiClient externalApiClient) {
        this.optimizer = optimizer;
        this.recommender = recommender;
        this.externalApiClient = externalApiClient;
    }

    @PostMapping("/optimize")
    public Map<String,Object> optimize(@RequestBody Order order) {
        return optimizer.optimizePacking(order);
    }

    @PostMapping("/recommend")
    public Map<String,Object> recommend(@RequestBody Order order) {
        Map<String,Object> out = new HashMap<>();
        List<String> recs = recommender.recommend(order, null, openaiKey);
        out.put("recommendations", recs);
        out.put("carrierRateUPS", externalApiClient.getCarrierRate("UPS","A","B", 10));
        out.put("cin7InventorySample", externalApiClient.fetchCin7Inventory("SAMPLE_SKU"));
        return out;
    }
}
