package com.bhumika.rewards.dto;

import java.util.List;

/**
 * Represents rewards of a customer.
 */
public class CustomerRewardsDto {

    private Long customerId;
    private String customerName;
    private List<MonthlyPointsDto> monthly;
    private int total;

    public CustomerRewardsDto(Long customerId, String customerName,
                              List<MonthlyPointsDto> monthly, int total) {
        this.customerId = customerId;
        this.customerName = customerName;
        this.monthly = monthly;
        this.total = total;
    }

    public Long getCustomerId() {
        return customerId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public List<MonthlyPointsDto> getMonthly() {
        return monthly;
    }

    public int getTotal() {
        return total;
    }
}
