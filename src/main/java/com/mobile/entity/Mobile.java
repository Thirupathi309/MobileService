package com.mobile.entity;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
@Entity
public class Mobile {
	@Id
	 @GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer itemId;
	private String brandName;
	private String mobileTyupe;
	private String mobileModel;
	private String camera;
	private String processor;
	private String battry;
	private Double price;

@CreationTimestamp
@Column(name = "created_date", updatable = false)
private LocalDateTime createdDate;

@UpdateTimestamp
@Column(name = "Updated_date", insertable = false)
private LocalDateTime updatedDate;

public Integer getItemId() {
	return itemId;
}

public void setItemId(Integer itemId) {
	this.itemId = itemId;
}

public String getBrandName() {
	return brandName;
}

public void setBrandName(String brandName) {
	this.brandName = brandName;
}

public String getMobileTyupe() {
	return mobileTyupe;
}

public void setMobileTyupe(String mobileTyupe) {
	this.mobileTyupe = mobileTyupe;
}

public String getMobileModel() {
	return mobileModel;
}

public void setMobileModel(String mobileModel) {
	this.mobileModel = mobileModel;
}

public String getCamera() {
	return camera;
}

public void setCamera(String camera) {
	this.camera = camera;
}

public String getProcessor() {
	return processor;
}

public void setProcessor(String processor) {
	this.processor = processor;
}

public String getBattry() {
	return battry;
}

public void setBattry(String battry) {
	this.battry = battry;
}

public Double getPrice() {
	return price;
}

public void setPrice(Double price) {
	this.price = price;
}

public LocalDateTime getCreatedDate() {
	return createdDate;
}

public void setCreatedDate(LocalDateTime createdDate) {
	this.createdDate = createdDate;
}

public LocalDateTime getUpdatedDate() {
	return updatedDate;
}

public void setUpdatedDate(LocalDateTime updatedDate) {
	this.updatedDate = updatedDate;
}
}


