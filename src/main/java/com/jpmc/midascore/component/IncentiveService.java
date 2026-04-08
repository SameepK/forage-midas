package com.jpmc.midascore.component;

import com.jpmc.midascore.foundation.Incentive;
import com.jpmc.midascore.foundation.Transaction;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class IncentiveService {

    private final RestTemplate restTemplate = new RestTemplate();
    private final String incentiveApiUrl = "http://localhost:8080/incentive";

    public Incentive getIncentive(Transaction transaction) {
        try {
            return restTemplate.postForObject(incentiveApiUrl, transaction, Incentive.class);
        } catch (Exception e) {
            return new Incentive();
        }
    }
}