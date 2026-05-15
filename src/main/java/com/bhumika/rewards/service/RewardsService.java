package com.bhumika.rewards.service;

import com.bhumika.rewards.calculator.RewardCalculator;
import com.bhumika.rewards.domain.Customer;
import com.bhumika.rewards.domain.Transaction;
import com.bhumika.rewards.dto.CustomerRewardsDto;
import com.bhumika.rewards.dto.MonthlyPointsDto;
import com.bhumika.rewards.dto.RewardsResponseDto;
import com.bhumika.rewards.repository.CustomerRepository;
import com.bhumika.rewards.repository.TransactionRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Service to calculate reward points per customer per month and total.
 */
@Service
public class RewardsService {

    private final TransactionRepository transactionRepository;
    private final CustomerRepository customerRepository;
    private final RewardCalculator rewardCalculator;

    public RewardsService(TransactionRepository transactionRepository,
                          CustomerRepository customerRepository,
                          RewardCalculator rewardCalculator) {
        this.transactionRepository = transactionRepository;
        this.customerRepository = customerRepository;
        this.rewardCalculator = rewardCalculator;
    }

    public RewardsResponseDto getRewards(LocalDate from, LocalDate to) {

        List<Transaction> transactions =
                transactionRepository.findByTransactionDateBetween(from, to);

        Map<Long, Customer> customerMap =
                customerRepository.findAll()
                        .stream()
                        .collect(Collectors.toMap(Customer::getId, c -> c));

        // ✅ Group by Customer → Month (NO HARD-CODED MONTHS)
        Map<Long, Map<YearMonth, Integer>> grouped =
                transactions.stream().collect(
                        Collectors.groupingBy(
                                Transaction::getCustomerId,
                                Collectors.groupingBy(
                                        t -> YearMonth.from(t.getTransactionDate()),
                                        Collectors.summingInt(
                                                t -> rewardCalculator.calculatePoints(t.getAmount())
                                        )
                                )
                        )
                );

        List<CustomerRewardsDto> result = new ArrayList<>();

        for (Map.Entry<Long, Map<YearMonth, Integer>> entry : grouped.entrySet()) {

            Long customerId = entry.getKey();
            Customer customer = customerMap.get(customerId);

            Map<YearMonth, Integer> monthMap = entry.getValue();

            List<MonthlyPointsDto> monthly = monthMap.entrySet().stream()
                    .sorted(Map.Entry.comparingByKey())
                    .map(e -> new MonthlyPointsDto(
                            e.getKey().toString(),
                            e.getValue()
                    ))
                    .toList();

            int total = monthMap.values().stream()
                    .mapToInt(Integer::intValue)
                    .sum();

            result.add(new CustomerRewardsDto(
                    customerId,
                    customer.getName(),
                    monthly,
                    total
            ));
        }

        return new RewardsResponseDto(from, to, result);
    }
}
