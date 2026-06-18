package com.wipro.ecom.dtos;

import lombok.Getter;
import lombok.Setter;

public class CustomerTrendDTO {

    private String date;
    private Long activeUsers;
	public String getDate() {
		return date;
	}
	public void setDate(String date) {
		this.date = date;
	}
	public Long getActiveUsers() {
		return activeUsers;
	}
	public void setActiveUsers(Long activeUsers) {
		this.activeUsers = activeUsers;
	}
    
}