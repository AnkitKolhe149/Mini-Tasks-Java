package com.example.demo.dto;

import org.jspecify.annotations.Nullable;

import lombok.Data;

@Data
public class AuthRequest {

    private String username;
    private String password;
    
	public String getUsername() {
		// TODO Auto-generated method stub
		return username;
	}

	public @Nullable CharSequence getPassword() {
		// TODO Auto-generated method stub
		return password;
	}
}