package com.telusko.springmvc.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Coder {
	@Id
	public int coderId;
	public String coderName;

	// ✅ Default constructor (required by Hibernate)
	public Coder() {
    }
	
	@Override
	public String toString() {
		return "Coder [coderId=" + coderId + ", coderName=" + coderName + "]";
	}

	public int getCoderId() {
		return coderId;
	}

	public void setCoderId(int coderId) {
		this.coderId = coderId;
	}

	public Coder(int coderId, String coderName) {
		super();
		this.coderId = coderId;
		this.coderName = coderName;
	}

	public String getCoderName() {
		return coderName;
	}

	public void setCoderName(String coderName) {
		this.coderName = coderName;
	}

}
