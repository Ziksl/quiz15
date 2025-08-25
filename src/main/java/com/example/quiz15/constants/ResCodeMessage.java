package com.example.quiz15.constants;

public enum ResCodeMessage {
	SUCCESS(200,"Success"),//
	PASSWORD_ERROR(400,"Password Error"),//
	EMAIL_EXISTS(400,"Email Exists"),//
	ADD_INFO_ERROR(400,"Add_Info Error"),//
	NOT_FOUND(404,"Not Found"),//
	PASSWORD_MISMATCH(400, "Password Mismatch!!"),//
	QUIZ_CREATE_ERROR(400,"Quiz Create Error"),//
	DATE_fORMAT_ERROR(400,"Date Format Error" ),//
	QUESTION_TYPE_ERROR(400,"Question Type Error"),//
	OPTOINS_SUFFICIENT(400, "Options insufficient!!"),//
	TEXT_HAS_OPTIONS_ERROR(400, "Text Has Options Error!!"),//
	QUIZ_UPDATE_FALED(400,"Quiz Update Faled");
	
	
    private int code;
	private String message;
	
	//enum沒有預設建構方法
	//帶有參數的建構方法一定要有
	private ResCodeMessage(int code, String message) {
		this.code = code;
		this.message = message;
	}

	public int getCode() {
		return code;
	}

	

	public String getMessage() {
		return message;
	}

	
	
}
