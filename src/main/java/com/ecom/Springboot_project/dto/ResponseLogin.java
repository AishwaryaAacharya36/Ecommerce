package com.ecom.Springboot_project.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ResponseLogin {
	
	private String message;
	private boolean success;

	public ResponseLogin(String string, boolean b) {
		// TODO Auto-generated constructor stub
	}
	public Object getPassword() {
		// TODO Auto-generated method stub
		return null;
	}
	public String getEmail() {
		// TODO Auto-generated method stub
		return null;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public boolean isSuccess() {
		return success;
	}
	public void setSuccess(boolean success) {
		this.success = success;
	}
	@Override
	public String toString() {
		return "ResponseLogin [message=" + message + ", success=" + success + "]";
	}
	
	
}
