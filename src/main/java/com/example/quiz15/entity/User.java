package com.example.quiz15.entity;


import com.example.quiz15.constants.constantsMessage;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

@Entity
@Table(name="user")
public class User {//這裡做參數檢查，所以不用弄到Serviceimpl那裏
    
	
	//@NotBlank限制字串值不能為null或空字串或全空白字串
	@NotBlank(message=constantsMessage.NAME_ERROR)
	@Column(name ="name")
	private String name;
	
	@NotNull(message=constantsMessage.NOT_NULL)
	@Pattern(regexp = "09\\d{8}",message=constantsMessage.PHONE_FORMAT_ERROR)
	@Column(name ="phone")
	private String phone;
	
	@NotBlank(message=constantsMessage.EMAIL_ERROR)
	@Id
	@Column(name ="email")
	private String email;
	
	//年齡非必填所以設0
	@Min(value=0,message=constantsMessage.AGE_ERROR)
	@Column(name ="age")
	private int age;
	
	@NotBlank(message=constantsMessage.PASSWORD_ERROR)
	@Column(name ="password")
	private String password;

	
	
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}
	
}
