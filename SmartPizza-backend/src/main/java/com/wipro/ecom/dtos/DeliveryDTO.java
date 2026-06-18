package com.wipro.ecom.dtos;

import lombok.Getter;
import lombok.Setter;

public class DeliveryDTO {

	private double eta;
    private Long id;
    private Long orderId;
    private String status;
    
    private double latitude;
    private double longitude;

    private String agentName;

    private double customerLatitude;
    private double customerLongitude;
	public double getEta() {
		return eta;
	}
	public void setEta(double eta) {
		this.eta = eta;
	}
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public Long getOrderId() {
		return orderId;
	}
	public void setOrderId(Long orderId) {
		this.orderId = orderId;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public double getLatitude() {
		return latitude;
	}
	public void setLatitude(double latitude) {
		this.latitude = latitude;
	}
	public double getLongitude() {
		return longitude;
	}
	public void setLongitude(double longitude) {
		this.longitude = longitude;
	}
	public String getAgentName() {
		return agentName;
	}
	public void setAgentName(String agentName) {
		this.agentName = agentName;
	}
	public double getCustomerLatitude() {
		return customerLatitude;
	}
	public void setCustomerLatitude(double customerLatitude) {
		this.customerLatitude = customerLatitude;
	}
	public double getCustomerLongitude() {
		return customerLongitude;
	}
	public void setCustomerLongitude(double customerLongitude) {
		this.customerLongitude = customerLongitude;
	}
    
    
}