package com.unnati.blog.services;

import java.util.List;

import com.unnati.blog.payloads.UserDto;

public interface UserServices {
	
	UserDto createUser(UserDto user);
	UserDto updateUser(UserDto user, Integer userId);
	void deleteUser(Integer userId);
	UserDto getUserById(Integer userId);
	List <UserDto> getAllUsers();
	

}
