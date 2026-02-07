package com.unnati.blog.services.impl;

import java.util.Collection;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.unnati.blog.entities.User;
import com.unnati.blog.exceptions.ResourceNotFoundException;
import com.unnati.blog.payloads.UserDto;
import com.unnati.blog.reopositeries.UserRepo;
import com.unnati.blog.services.UserServices;


@Service

public class UserServiceImpl implements UserServices {

	@Autowired 
	private UserRepo userRepo;
	
	@Autowired
	private ModelMapper modelMapper;
	
	public User dtoToUser(UserDto userDto) {
		User user=this.modelMapper.map(userDto, User.class);
		return user;
	}
	
	
	public UserDto userToDto(User user) {
		UserDto userDto=this.modelMapper.map(user, UserDto.class);
		return userDto;
	}
	
	
//create	
	
	@Override
	public UserDto createUser(UserDto userDto) {

	    User user = modelMapper.map(userDto, User.class);
	    User savedUser = userRepo.save(user);

	    return modelMapper.map(savedUser, UserDto.class);
	}


	@Override
	public UserDto updateUser(UserDto userDto, Integer userId) {
		User user=userRepo.findById(userId).orElseThrow(()->new ResourceNotFoundException("User","Id",userId));
		
		user.setName(userDto.getName());
		user.setEmail(userDto.getEmail());
		user.setPassword(userDto.getPassword());
		user.setAbout(userDto.getAbout());
		
		User updateUser =userRepo.save(user);
		return modelMapper.map(updateUser, UserDto.class);
	}

	@Override
	public void deleteUser(Integer userId) {
		User user= userRepo.findById(userId).orElseThrow(()->new ResourceNotFoundException("User","Id",userId));
		userRepo.delete(user);
		
	}

	@Override
	public UserDto getUserById(Integer userId) {
		 User user = userRepo.findById(userId)
	                .orElseThrow(() -> new RuntimeException("User not found with id : " + userId));

	        return modelMapper.map(user, UserDto.class);
	}

	@Override
	public List<UserDto> getAllUsers() {
		List<User>users=userRepo.findAll();
		List<UserDto>userDtos=users.stream().map(user->this.userToDto(user)).collect(Collectors.toList());
		
		return userDtos;
	}

}
