package edu.jsp.AuthenticationANDauthorization.service;

import java.beans.Encoder;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class Employeepassword_haser {

	public static void main(String[] args) {
		
		BCryptPasswordEncoder encoder= new BCryptPasswordEncoder(12);
		
		String pt="keyan123";
		String passwordhashed=encoder.encode(pt);
		System.out.println(passwordhashed+":");

	}

}
