package com.wipro.ecom.dtos;

import java.util.List;

import lombok.Getter;
import lombok.Setter;

public class DeliveryAnalyticsDTO {

    private List<Object[]> deliveryStats;

	public List<Object[]> getDeliveryStats() {
		return deliveryStats;
	}

	public void setDeliveryStats(List<Object[]> deliveryStats) {
		this.deliveryStats = deliveryStats;
	}
    
    
}