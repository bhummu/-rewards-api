package com.bhumika.rewards.dto;

import java.time.LocalDate;
import java.util.List;

/**
 * API response for rewards.
 */
public class RewardsResponseDto {

    private LocalDate from;
    private LocalDate to;
    private List<CustomerRewardsDto> customers;

    public RewardsResponseDto(LocalDate from, LocalDate to,
                              List<CustomerRewardsDto> customers) {
        this.from = from;
        this.to = to;
        this.customers = customers;
    }

    public LocalDate getFrom() {
        return from;
    }

    public LocalDate getTo() {
        return to;
    }

    public List<CustomerRewardsDto> getCustomers() {
        return customers;
    }
}
