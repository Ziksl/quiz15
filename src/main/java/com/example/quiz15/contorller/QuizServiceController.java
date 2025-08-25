package com.example.quiz15.contorller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.quiz15.service.ifs.QuizService;
import com.example.quiz15.vo.BasicRes;
import com.example.quiz15.vo.QuizCreateReq;
import com.example.quiz15.vo.QuizUpdateReq;

import jakarta.validation.Valid;

@ControllerAdvice
@RestController
public class QuizServiceController {

	@Autowired
	private QuizService quizService;
	
	
	@PostMapping("quiz/create")
	public BasicRes create(@Valid @RequestBody QuizCreateReq req) throws Exception {
		return quizService.create(req);
		
	}
	@PostMapping("quiz/update")
	public BasicRes update(@Valid@RequestBody QuizUpdateReq req) throws Exception{
	   return quizService.update(req);
}





}
