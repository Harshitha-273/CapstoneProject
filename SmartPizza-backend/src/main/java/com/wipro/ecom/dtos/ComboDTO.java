package com.wipro.ecom.dtos;

import java.util.List;

import lombok.Getter;
import lombok.Setter;

public class ComboDTO {

    private List<ProductDTO> products;
    private double totalPrice;
    private String comboName;
    private String aiSuggestion;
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
	public String getComboName() {
		return comboName;
	}
	public void setComboName(String comboName) {
		this.comboName = comboName;
	}
	public String getAiSuggestion() {
		return aiSuggestion;
	}
	public void setAiSuggestion(String aiSuggestion) {
		this.aiSuggestion = aiSuggestion;
	}
    
    
}