package com.dhij.app.com.dhij.app.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "Helper")
public class Helper {
	@Id
	private int id;
	
	public Helper(int id, String name, String role, String specialty) {
		super();
		this.id = id;
		this.name = name;
		this.role = role;
		this.specialty = specialty;
	}
	
	protected Helper() {
    }
	private String name;
	private String role;
	private String specialty;
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getRole() {
		return role;
	}
	public void setRole(String role) {
		this.role = role;
	}
	public String getSpecialty() {
		return specialty;
	}
	public void setSpecialty(String specialty) {
		this.specialty = specialty;
	}

}
