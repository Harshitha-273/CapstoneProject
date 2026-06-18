package com.wipro.ecom.dtos;

import lombok.Getter;
import lombok.Setter;

public class UserPreferencesDTO {

    private Long userId;
    private String favoriteCategory;
    private String favoriteSize;
	public Long getUserId() {
		return userId;
	}
	public void setUserId(Long userId) {
		this.userId = userId;
	}
	public String getFavoriteCategory() {
		return favoriteCategory;
	}
	public void setFavoriteCategory(String favoriteCategory) {
		this.favoriteCategory = favoriteCategory;
	}
	public String getFavoriteSize() {
		return favoriteSize;
	}
	public void setFavoriteSize(String favoriteSize) {
		this.favoriteSize = favoriteSize;
	}
    
    
}