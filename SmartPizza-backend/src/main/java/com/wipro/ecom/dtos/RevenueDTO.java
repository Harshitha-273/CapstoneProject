package com.wipro.ecom.dtos;


import lombok.Getter;
import lombok.Setter;

public class RevenueDTO {

    private Double totalRevenue;
    private Double dailyRevenue;
	public Double getTotalRevenue() {
		return totalRevenue;
	}
	public void setTotalRevenue(Double totalRevenue) {
		this.totalRevenue = totalRevenue;
	}
	public Double getDailyRevenue() {
		return dailyRevenue;
	}
	public void setDailyRevenue(Double dailyRevenue) {
		this.dailyRevenue = dailyRevenue;
	}
    
}