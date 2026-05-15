package com.bhumika.rewards.calculator;

import org.junit.jupiter.api.Test;
import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

public class RewardCalculatorTest {

    private final RewardCalculator calculator = new RewardCalculator();

    @Test
    void testBelow50() {
        assertEquals(0, calculator.calculatePoints(BigDecimal.valueOf(40)));
    }

    @Test
    void testBetween50And100() {
        assertEquals(20, calculator.calculatePoints(BigDecimal.valueOf(70)));
    }

    @Test
    void testExactly100() {
        assertEquals(50, calculator.calculatePoints(BigDecimal.valueOf(100)));
    }

    @Test
    void testAbove100() {
        assertEquals(90, calculator.calculatePoints(BigDecimal.valueOf(120)));
    }

    @Test
    void testNegativeAmount() {
        assertThrows(RuntimeException.class,
                () -> calculator.calculatePoints(BigDecimal.valueOf(-10)));
    }
}