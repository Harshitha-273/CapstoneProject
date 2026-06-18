package com.wipro.ecom.dtos;

import lombok.Getter;
import lombok.Setter;

public class DailyOrderDTO {
    private String date;
    private long count;
	public String getDate() {
		return date;
	}
	public void setDate(String date) {
		this.date = date;
	}
	public long getCount() {
		return count;
	}
	public void setCount(long count) {
		this.count = count;
	}
    
    
}
