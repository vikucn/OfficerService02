package com.officer.model;

import java.time.LocalDate;
import java.time.LocalDateTime;

import com.officer.enums.DeliveryType;
import com.officer.enums.PackingPreference;
import com.officer.enums.ParcelStatus;

import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;



public class Booking {

	
	 private int bookingID ;
	

    private String rec_name;
	
    private String rec_address;

    private int rec_pin;

    private String rec_mobileNumber;

    private Double weight;

    private String contents_description;
	@Enumerated(EnumType.STRING) 
    private DeliveryType delivery_type;
	@Enumerated(EnumType.STRING) 
	private PackingPreference packing_preference;
	
	private  LocalDateTime pickup_time;
	
	private LocalDateTime dropoff_time;

	
	private double par_serviceCost;
    
	private LocalDateTime paymentTime;
	@Enumerated(EnumType.STRING) 
	private ParcelStatus par_status;
 
	private LocalDate date_of_booking;

	private int userID;

	public int getBookingID() {
		return bookingID;
	}

	public void setBookingID(int bookingID) {
		this.bookingID = bookingID;
	}

	public String getRec_name() {
		return rec_name;
	}

	public void setRec_name(String rec_name) {
		this.rec_name = rec_name;
	}

	public String getRec_address() {
		return rec_address;
	}

	public void setRec_address(String rec_address) {
		this.rec_address = rec_address;
	}

	public int getRec_pin() {
		return rec_pin;
	}

	public void setRec_pin(int rec_pin) {
		this.rec_pin = rec_pin;
	}

	public String getRec_mobileNumber() {
		return rec_mobileNumber;
	}

	public void setRec_mobileNumber(String rec_mobileNumber) {
		this.rec_mobileNumber = rec_mobileNumber;
	}

	public Double getWeight() {
		return weight;
	}

	public void setWeight(Double weight) {
		this.weight = weight;
	}

	public String getContents_description() {
		return contents_description;
	}

	public void setContents_description(String contents_description) {
		this.contents_description = contents_description;
	}

	public DeliveryType getDelivery_type() {
		return delivery_type;
	}

	public void setDelivery_type(DeliveryType delivery_type) {
		this.delivery_type = delivery_type;
	}

	public PackingPreference getPacking_preference() {
		return packing_preference;
	}

	public void setPacking_preference(PackingPreference packing_preference) {
		this.packing_preference = packing_preference;
	}

	public LocalDateTime getPickup_time() {
		return pickup_time;
	}

	public void setPickup_time(LocalDateTime pickup_time) {
		this.pickup_time = pickup_time;
	}

	public LocalDateTime getDropoff_time() {
		return dropoff_time;
	}

	public void setDropoff_time(LocalDateTime dropoff_time) {
		this.dropoff_time = dropoff_time;
	}

	public double getPar_serviceCost() {
		return par_serviceCost;
	}

	public void setPar_serviceCost(double par_serviceCost) {
		this.par_serviceCost = par_serviceCost;
	}

	public LocalDateTime getPaymentTime() {
		return paymentTime;
	}

	public void setPaymentTime(LocalDateTime paymentTime) {
		this.paymentTime = paymentTime;
	}

	public ParcelStatus getPar_status() {
		return par_status;
	}

	public void setPar_status(ParcelStatus par_status) {
		this.par_status = par_status;
	}

	public LocalDate getDate_of_booking() {
		return date_of_booking;
	}

	public void setDate_of_booking(LocalDate date_of_booking) {
		this.date_of_booking = date_of_booking;
	}

	

	public int getUserID() {
		return userID;
	}

	public void setUserID(int userID) {
		this.userID = userID;
	}

	@Override
	public String toString() {
		return "Booking [bookingID=" + bookingID + ", rec_name=" + rec_name + ", rec_address=" + rec_address
				+ ", rec_pin=" + rec_pin + ", rec_mobileNumber=" + rec_mobileNumber + ", weight=" + weight
				+ ", contents_description=" + contents_description + ", delivery_type=" + delivery_type
				+ ", packing_preference=" + packing_preference + ", pickup_time=" + pickup_time + ", dropoff_time="
				+ dropoff_time + ", par_serviceCost=" + par_serviceCost + ", paymentTime=" + paymentTime
				+ ", par_status=" + par_status + ", date_of_booking=" + date_of_booking + ", userID=" + userID
				+ "]";
	}


	
	



    
    
	
}
