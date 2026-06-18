package com.wipro.ecom.dtos;

import java.util.List;

import lombok.Getter;
import lombok.Setter;

public class CustomerAnalyticsDTO {

    private List<Object[]> topCustomers;

	public List<Object[]> getTopCustomers() {
		return topCustomers;
	}

	public void setTopCustomers(List<Object[]> topCustomers) {
		this.topCustomers = topCustomers;
	}
    
    
}