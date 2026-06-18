package com.wipro.ecom.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "deliveries")
public class Delivery {

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    private String status;
    
    @DecimalMin("-90.0") @DecimalMax("90.0")
    private double latitude;
    
    @DecimalMin("-180.0") @DecimalMax("180.0")
    private double longitude;

    @OneToOne
    @JoinColumn(name="order_id")
    private Order order;

    private Double deliveryTime;
    
    @ManyToOne
    @JoinColumn(name="agent_id")
    private DeliveryAgent agent;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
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

	public Order getOrder() {
		return order;
	}

	public void setOrder(Order order) {
		this.order = order;
	}

	public Double getDeliveryTime() {
		return deliveryTime;
	}

	public void setDeliveryTime(Double deliveryTime) {
		this.deliveryTime = deliveryTime;
	}

	public DeliveryAgent getAgent() {
		return agent;
	}

	public void setAgent(DeliveryAgent agent) {
		this.agent = agent;
	}
    
    
}