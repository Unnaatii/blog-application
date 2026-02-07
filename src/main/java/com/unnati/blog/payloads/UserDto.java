package com.unnati.blog.payloads;

import lombok.AllArgsConstructor;
import lombok.Getter;

import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Getter
@Setter
@AllArgsConstructor
public class UserDto {
	
	
private Integer id;
	
	
	private String name;
	
	
	private String email;
	
	
	private String password;
	
	
	private String about;

}
