package com.officer.model;



import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;


@Entity
public class Officer {

	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int OfficerId;

	
	private int userID;


	public int getOfficerId() {
		return OfficerId;
	}


	public void setOfficerId(int officerId) {
		OfficerId = officerId;
	}


	public int getUserID() {
		return userID;
	}


	public void setUserID(int userID) {
		this.userID = userID;
	}



	
	
	
}
