package com.example.quiz15.constants;

public enum QuestionType {
       SINGLE("single"),//
       MULTI("multi"),//
       TEXT("text");
       
	
	
	
	
	
	
	
	
	
	
	private String type;

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	private QuestionType(String type) {
		this.type = type;
	}
	
	
	
	
	
	
	
}
