package com.prakash.entity;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

@Entity
@Table(name = "TBL_PRODUCTS")
public class ProductEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	
	@Column(name = "SKU")
	private String sku;
	
	@Column(name = "PRODUCT_NAME")
	private String productName;
	
	@Column(name= "DESCRIPTION")
	private String description;
	
	@Column(name = "UNIT_PRICE")
	private Double unitPrice;
	
	@Column(name = "AVAILABLE")
	private Boolean available;
	
	@Column(name = "UNITS_IN_STOCK")
	private Integer unitsInStock;
	
	@Column(name = "DATE_CREATED")
	@CreationTimestamp
	private LocalDateTime dateCreated;
	
	@Column(name = "LAST_UPDATED")
	@UpdateTimestamp
	private LocalDateTime lastUpdated;

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getSku() {
		return sku;
	}

	public void setSku(String sku) {
		this.sku = sku;
	}

	public String getProductName() {
		return productName;
	}

	public void setProductName(String productName) {
		this.productName = productName;
	}
	
	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public Double getUnitPrice() {
		return unitPrice;
	}

	public void setUnitPrice(Double unitPrice) {
		this.unitPrice = unitPrice;
	}

	public Boolean getAvailable() {
		return available;
	}

	public void setAvailable(Boolean available) {
		this.available = available;
	}

	public Integer getUnitsInStock() {
		return unitsInStock;
	}

	public void setUnitsInStock(Integer unitsInStock) {
		this.unitsInStock = unitsInStock;
	}

	public LocalDateTime getDateCreated() {
		return dateCreated;
	}

	public void setDateCreated(LocalDateTime dateCreated) {
		this.dateCreated = dateCreated;
	}

	public LocalDateTime getLastUpdated() {
		return lastUpdated;
	}

	public void setLastUpdated(LocalDateTime lastUpdated) {
		this.lastUpdated = lastUpdated;
	}

	@Override
	public String toString() {
		return "ProductEntity [id=" + id + ", sku=" + sku + ", productName=" + productName + ", description="
				+ description + ", unitPrice=" + unitPrice + ", available=" + available + ", unitsInStock="
				+ unitsInStock + ", dateCreated=" + dateCreated + ", lastUpdated=" + lastUpdated + "]";
	}
	
}
