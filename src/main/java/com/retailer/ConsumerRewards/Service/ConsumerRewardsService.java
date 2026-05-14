package com.retailer.ConsumerRewards.Service;


import com.retailer.ConsumerRewards.Dto.RewardsResponse;
import com.retailer.ConsumerRewards.Entity.ConsumerTransaction;
import com.retailer.ConsumerRewards.Repository.ConsumerTransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.Month;
import java.time.format.DateTimeFormatter;
import java.util.DoubleSummaryStatistics;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Service class responsible for calculating
 * reward points for consumer transactions.
 *
 * Reward Rules:
 * - 2 points for every dollar spent above $100
 * - 1 point for every dollar spent between $50 and $100
 */

@Service
public class ConsumerRewardsService {

    @Autowired
    ConsumerTransactionRepository rewards_repo;

    /**
     * Calculates monthly reward summary for all customers.
     *
     * @return list containing customer monthly reward summaries
     */

    public List<RewardsResponse> getMonthlyConsumerRewards(){
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MMM-yyyy HH:mm:ss");

        List<ConsumerTransaction> transactions = rewards_repo.addConsumerTransactions();

        Map<Integer, Map<Month, DoubleSummaryStatistics>> consumer_monthly_rewards = transactions.stream()
                .collect(Collectors.groupingBy(ConsumerTransaction::getConsumerId,
                        Collectors.groupingBy(transaction-> LocalDate.parse(transaction.getTransactionDate(),formatter).getMonth()
                        ,Collectors.summarizingDouble(transaction->calculateRewards(transaction.getAmountSpent())))
                ));

        return consumer_monthly_rewards.entrySet().stream()
                .map(consumerEntry->{
                    Integer consumerId = consumerEntry.getKey();
                    Map<Month, Double> monthlyRewards =
                            consumerEntry.getValue()

                                    .entrySet()

                                    .stream()

                                    .collect(Collectors.toMap(
                                            Map.Entry::getKey,
                                            entry ->
                                                    entry.getValue().getSum()
                                    ));
                    Double totalRewardsPoint =
                            consumerEntry.getValue()

                                    .values()

                                    .stream()

                                    .mapToDouble(
                                            DoubleSummaryStatistics::getSum
                                    )
                                    .sum();
                    return new RewardsResponse(
                            consumerId,
                            monthlyRewards,
                            totalRewardsPoint
                    );
                }).collect(Collectors.toList());
    }
    /**
     * Calculates reward points for a transaction amount.
     *
     * Rules:
     * - 2 points for every dollar above 100
     * - 1 point for every dollar between 50 and 100
     *
     * @param amountSpent transaction amount
     * @return reward points
     */

    public int calculateRewards(double amount){
        if(amount <=50) return 0;
        if(amount>=50 && amount<=100) return 50;
        return (int) (50+(amount-100)*2);
    }


}
