package com.example.quiz15.contorller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.quiz15.service.ifs.userService;
import com.example.quiz15.vo.BasicRes;
import com.example.quiz15.vo.addInfoReq;
import com.example.quiz15.vo.loginReq;

import jakarta.validation.Valid;

@CrossOrigin//可提供跨域資源共享的請求(雖然前後端系統都在自己的同一台電腦裡，但前端呼叫後端的API時會被
//認為是跨域)
@RestController // 介面層
public class quizContorller {

	@Autowired
	private userService userservice;

	@PostMapping(value = "user/addInfo")
	public BasicRes addInfo(@Valid @RequestBody addInfoReq req) {
		return userservice.addInfo(req);
	}

	@PostMapping(value = "user/login")
	public BasicRes login(@Valid @RequestBody loginReq req) {
		return userservice.login(req);
	}

}
