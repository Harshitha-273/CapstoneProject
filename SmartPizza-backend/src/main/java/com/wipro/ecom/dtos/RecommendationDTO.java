package com.wipro.ecom.dtos;

import java.util.List;

import lombok.Getter;
import lombok.Setter;

public class RecommendationDTO {

    private String title;               // Combo name
    private List<ProductDTO> products;  // matched products
    private double totalPrice;          // calculated
    private String aiText;              // raw AI output
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public List<ProductDTO> getProducts() {
		return products;
	}
	public void setProducts(List<ProductDTO> products) {
		this.products = products;
	}
	public double getTotalPrice() {
		return totalPrice;
	}
	public void setTotalPrice(double totalPrice) {
		this.totalPrice = totalPrice;
	}
	public String getAiText() {
		return aiText;
	}
	public void setAiText(String aiText) {
		this.aiText = aiText;
	}
    
    
}