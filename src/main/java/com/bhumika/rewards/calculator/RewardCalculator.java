package com.bhumika.rewards.calculator;

import org.springframework.stereotype.Component;

import java.math.BigDecimal;

/**
 * Calculates reward points based on transaction amount.
 */
@Component
public class RewardCalculator {

    public int calculatePoints(BigDecimal amount) {

        if (amount == null) {
            throw new RuntimeException("Amount cannot be null");
        }

        if (amount.compareTo(BigDecimal.ZERO) < 0) {
            throw new RuntimeException("Amount cannot be negative");
        }

        int points = 0;

        if (amount.compareTo(BigDecimal.valueOf(50)) > 0) {

            if (amount.compareTo(BigDecimal.valueOf(100)) > 0) {
                // Above 100
                points += (amount.intValue() - 100) * 2;
                points += 50;
            } else {
                // Between 50 and 100
                points += (amount.intValue() - 50);
            }
        }

        return points;
    }
}
