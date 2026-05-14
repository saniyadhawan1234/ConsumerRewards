package com.retailer.ConsumerRewards.Repository;

import com.retailer.ConsumerRewards.Entity.ConsumerTransaction;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class ConsumerTransactionRepository {

    public List<ConsumerTransaction> addConsumerTransactions() {

        return List.of(
                new ConsumerTransaction(121, "13-Jan-2026 10:36:19", 160.10),
                new ConsumerTransaction(121, "09-Jan-2026 10:36:19", 250.10),
                new ConsumerTransaction(121, "11-May-2026 10:36:19", 190.10),
                new ConsumerTransaction(121, "13-Feb-2026 10:36:19", 100.10),
                new ConsumerTransaction(121, "12-Feb-2026 10:36:19", 98.10),
                new ConsumerTransaction(121, "31-Mar-2026 10:36:19", 162.10),
                new ConsumerTransaction(122, "10-Feb-2026 10:36:19", 175.10),
                new ConsumerTransaction(122, "19-Jan-2026 10:36:19", 155.10),
                new ConsumerTransaction(122, "15-Mar-2026 10:36:19", 135.10),
                new ConsumerTransaction(123, "08-Feb-2026 10:36:19", 120.10),
                new ConsumerTransaction(123, "07-Jan-2026 10:36:19", 78.10),
                new ConsumerTransaction(124, "11-Mar-2026 10:36:19", 160.10),
                new ConsumerTransaction(123, "10-Feb-2026 10:36:19", 178.10),
                new ConsumerTransaction(124, "09-Mar-2026 10:36:19", 165.10),
                new ConsumerTransaction(124, "11-Feb-2026 10:36:19", 78.10),
                new ConsumerTransaction(124, "12-Mar-2026 10:36:19", 110.10));

    }
}
