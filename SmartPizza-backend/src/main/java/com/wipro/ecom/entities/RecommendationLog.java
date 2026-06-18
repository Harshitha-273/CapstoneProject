package com.wipro.ecom.entities;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "recommendations_log")
public class RecommendationLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String recommendedItem;
    private LocalDateTime recommendedAt;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getRecommendedItem() {
		return recommendedItem;
	}

	public void setRecommendedItem(String recommendedItem) {
		this.recommendedItem = recommendedItem;
	}

	public LocalDateTime getRecommendedAt() {
		return recommendedAt;
	}

	public void setRecommendedAt(LocalDateTime recommendedAt) {
		this.recommendedAt = recommendedAt;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}
    
    
}