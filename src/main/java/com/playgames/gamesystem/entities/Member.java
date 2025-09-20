package com.playgames.gamesystem.entities;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "members")
public class Member{
	
	@Id
	private String id;
	
	private String name;
	
	private String phone;
	

	private double balance;
	
	public Member(String name, String phone, double balance) {
	    this.name = name;
	    this.phone = phone;
	    this.balance = balance;
	}
	
	@Override
	public String toString() {
	    return "Member{id='" + id + "', name='" + name + "', phone='" + phone + "', balance=" + balance + "}";
	}


    
    
    
    public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	
	public double getBalance() {
		return balance;
	}

	public void setBalance(double balance) {
		this.balance = balance;
	}

	
    
    
}