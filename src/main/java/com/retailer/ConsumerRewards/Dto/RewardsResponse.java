package com.retailer.ConsumerRewards.Dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.springframework.beans.factory.annotation.Autowired;

import java.time.Month;
import java.util.Map;

@AllArgsConstructor
@Getter
@Setter
@ToString
public class RewardsResponse {

    private int consumerId;
    private Map<Month,Double> monthlyRewards;
    private double totalRewards;

}
