package com.wipro.ecom.dtos;

import java.util.List;

import lombok.Getter;
import lombok.Setter;

public class DeliveryPerformanceDTO {

    private Double avgDeliveryTime;
    private List<Object[]> statusStats;
	public Double getAvgDeliveryTime() {
		return avgDeliveryTime;
	}
	public void setAvgDeliveryTime(Double avgDeliveryTime) {
		this.avgDeliveryTime = avgDeliveryTime;
	}
	public List<Object[]> getStatusStats() {
		return statusStats;
	}
	public void setStatusStats(List<Object[]> statusStats) {
		this.statusStats = statusStats;
	}
    
    

}