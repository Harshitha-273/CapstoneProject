package com.wipro.ecom.dtos;

import lombok.Getter;
import lombok.Setter;

public class HeatmapDTO {

    private String location;
    private Long orderCount;
	public String getLocation() {
		return location;
	}
	public void setLocation(String location) {
		this.location = location;
	}
	public Long getOrderCount() {
		return orderCount;
	}
	public void setOrderCount(Long orderCount) {
		this.orderCount = orderCount;
	}
    
    
}