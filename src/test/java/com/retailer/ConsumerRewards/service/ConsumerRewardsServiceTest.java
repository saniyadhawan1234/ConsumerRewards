package com.retailer.ConsumerRewards.service;

import com.retailer.ConsumerRewards.Dto.RewardsResponse;
import com.retailer.ConsumerRewards.Entity.ConsumerTransaction;
import com.retailer.ConsumerRewards.Repository.ConsumerTransactionRepository;
import com.retailer.ConsumerRewards.Service.ConsumerRewardsService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;
import java.util.List;

public class ConsumerRewardsServiceTest {

    @Mock
    private ConsumerTransactionRepository consumerTransactionRepo;

    @InjectMocks

    private ConsumerRewardsService consumerRewardsService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    /**
     * Tests reward calculation for amount above 100.
     */
    @Test
    void testCalculateRewardsAbove100() {

        double rewards = consumerRewardsService.calculateRewards(120);

        assertEquals(90, rewards);
    }

    /**
     * Tests reward calculation for amount between 50 and 100.
     */
    @Test
    void testCalculateRewardsBetween50And100() {

        double rewards = consumerRewardsService.calculateRewards(75);

        assertEquals(25, rewards);
    }
    /**
     * Tests reward calculation for amount below 50.
     */
    @Test
    void testCalculateRewardsBelow50() {

        double rewards = consumerRewardsService.calculateRewards(40);

        assertEquals(0, rewards);
    }
    /**
     * Tests reward calculation for exactly 100.
     */
    @Test
    void testCalculateRewardsExactly100() {

        double rewards = consumerRewardsService.calculateRewards(100);

        assertEquals(50, rewards);
    }
    /**
     * Tests reward calculation for negative amount.
     */
    @Test
    void testCalculateRewardsNegativeAmount() {

        double rewards = consumerRewardsService.calculateRewards(-50);

        assertEquals(0, rewards);
    }

    /**
     * Tests monthly reward aggregation.
     */
    @Test
    void testGetMonthlyRewards() {

        List<ConsumerTransaction> transactions = List.of(

                new ConsumerTransaction(
                        101,
                        "10-Jan-2026 10:00:00",
                        120
                ),

                new ConsumerTransaction(
                        101,
                        "15-Jan-2026 12:00:00",
                        75
                )
        );
        when(consumerTransactionRepo.addConsumerTransactions())
                .thenReturn(transactions);

        List<RewardsResponse> result =
                consumerRewardsService.getMonthlyConsumerRewards();

        assertNotNull(result);

        assertEquals(1, result.size());

        assertEquals(101,
                result.get(0).getConsumerId());

        assertEquals(115.0,
                result.get(0).getTotalRewards());
    }
    /**
     * Tests behavior when transaction list is empty.
     */
    @Test
    void testGetMonthlyRewardsEmptyTransactions() {

        when(consumerTransactionRepo.addConsumerTransactions())
                .thenReturn(List.of());

        List<RewardsResponse> result =
                consumerRewardsService.getMonthlyConsumerRewards();

        assertTrue(result.isEmpty());
    }

}