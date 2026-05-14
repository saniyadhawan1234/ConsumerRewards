package com.retailer.ConsumerRewards.Entity;


import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDate;

@Getter
@AllArgsConstructor
public class ConsumerTransaction {

    private int consumerId;
    private String transactionDate;
    private double amountSpent;
}
