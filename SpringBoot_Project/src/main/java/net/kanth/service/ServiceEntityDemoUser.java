package net.kanth.service;

import java.util.List;

import net.kanth.dto.PayloadUser;

public interface ServiceEntityDemoUser {

	public abstract PayloadUser saveUser(PayloadUser payload);
	
	public abstract List<PayloadUser> getAllUsers(); 
	
	public abstract String deleteById(Long id);
	
	public abstract PayloadUser findById(Long id);
	
	public abstract PayloadUser updateUserById(Long id,PayloadUser user);
	
}
