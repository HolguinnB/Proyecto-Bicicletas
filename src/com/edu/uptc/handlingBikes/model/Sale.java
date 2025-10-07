package com.edu.uptc.handlingBikes.model;

import java.io.Serializable;
import java.time.LocalDate;

public class Sale implements Serializable{
	private static final long serialVersionUID = 1L;
	
	 private String id;
	 private String bikeCode;   
	 private String customerName;
	 private int quantity;           
	 private String totalAmount;
	 private LocalDate saleDate;
	 
	public Sale(String id, String bikeCode, String customerName, int quantity, String totalAmount, LocalDate saleDate) {
		super();
		this.id = id;
		this.bikeCode = bikeCode;
		this.customerName = customerName;
		this.quantity = quantity;
		this.totalAmount = totalAmount;
		this.saleDate = saleDate;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getBikeCode() {
		return bikeCode;
	}

	public void setBikeCode(String bikeCode) {
		this.bikeCode = bikeCode;
	}

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public int getQuantity() {
		return quantity;
	}

	public void setQuantity(int quantity) { 
        if (quantity >= 1) {
            this.quantity = quantity; 
        }
	}

	public String getTotalAmount() {
		return totalAmount;
	}

	public void setTotalAmount(String totalAmount) {
		this.totalAmount = totalAmount;
	}

	public LocalDate getSaleDate() {
		return saleDate;
	}

	public void setSaleDate(LocalDate saleDate) {
		this.saleDate = saleDate;
	}

	@Override
	public String toString() {
		return "Sale [id=" + id + ", bikeCode=" + bikeCode + ", customerName=" + customerName + ", quantity=" + quantity
				+ ", totalAmount=" + totalAmount + ", saleDate=" + saleDate + "]";
	}
}