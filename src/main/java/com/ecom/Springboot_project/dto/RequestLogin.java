package com.ecom.Springboot_project.dto;

import lombok.Data;

@Data
public class RequestLogin {
	private String name;
	private String email;
	public String getEmail() {
		
		return email;
	}
	private String password;

	public String getPassword() {
	    return password;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	@Override
	public String toString() {
		return "RequestLogin [name=" + name + ", email=" + email + ", password=" + password + "]";
	}
	
}
