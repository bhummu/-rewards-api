package com.bhumika.rewards.dto;

/**
 * Represents reward points for a specific month.
 */
public class MonthlyPointsDto {

    private String month;
    private int points;

    public MonthlyPointsDto(String month, int points) {
        this.month = month;
        this.points = points;
    }

    public String getMonth() {
        return month;
    }

    public int getPoints() {
        return points;
    }
}

