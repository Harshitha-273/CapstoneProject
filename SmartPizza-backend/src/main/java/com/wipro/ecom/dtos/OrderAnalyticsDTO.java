package com.wipro.ecom.dtos;

import java.util.List;

import lombok.Getter;
import lombok.Setter;

public class OrderAnalyticsDTO {

    private long totalOrders;
    private List<Object[]> statusCounts;
	public long getTotalOrders() {
		return totalOrders;
	}
	public void setTotalOrders(long totalOrders) {
		this.totalOrders = totalOrders;
	}
	public List<Object[]> getStatusCounts() {
		return statusCounts;
	}
	public void setStatusCounts(List<Object[]> statusCounts) {
		this.statusCounts = statusCounts;
	}
    
    
}