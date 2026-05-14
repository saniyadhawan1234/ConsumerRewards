package com.retailer.ConsumerRewards.Controller;


import com.retailer.ConsumerRewards.Service.ConsumerRewardsService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST Controller exposing reward APIs.
 */
@RestController
@RequestMapping("/rewards")
public class ConsumerRewardsController {

    ConsumerRewardsService rewardsService;

    ConsumerRewardsController(ConsumerRewardsService rewardsService ){
        this.rewardsService = rewardsService;
    }
    /**
     * Fetches customer monthly rewards.
     *
     * @return list of customer reward summaries
     */
    @GetMapping("/consumer")
    public ResponseEntity<?> getConsumerRewards(){
        return ResponseEntity.ok(rewardsService.getMonthlyConsumerRewards());

    }
}
