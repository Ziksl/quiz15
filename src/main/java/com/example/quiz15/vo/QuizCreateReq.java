package com.example.quiz15.vo;

import java.time.LocalDate;
import java.util.List;

import com.example.quiz15.constants.constantsMessage;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

//一個QuizCreateReq表示一張問卷
public class QuizCreateReq {
	// 不帶問卷的編號是因為問卷編號是自動生成的流水號

	
	@NotBlank(message=constantsMessage.QUIZ_NAME_ERROR)
	private String name;
	
	@NotBlank(message=constantsMessage.QUIZ_DESCRIPTION_ERROR)
	private String description;
	
	@NotNull(message=constantsMessage.QUIZ_STRT_DATE_ERROR)
	private LocalDate startDate;
	
	@NotNull(message=constantsMessage.QUIZ_END_DATE_ERROR)
	private LocalDate endDate;
	
	
	private boolean published;
//====================================	
	//同一張問卷可能有多題，所以要用List
	@Valid//嵌套驗證:QuestionVo也有使用Validation驗證，所以要加上@Valid才會使其生效
	@NotEmpty(message=constantsMessage.QUESTION_VO_ERROR)
	private List<QuestionVo>questionList;
	
	
	
	
	
	
	
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public LocalDate getStartDate() {
		return startDate;
	}
	public void setStartDate(LocalDate startDate) {
		this.startDate = startDate;
	}
	public LocalDate getEndDate() {
		return endDate;
	}
	public void setEndDate(LocalDate endDate) {
		this.endDate = endDate;
	}
	public boolean isPublished() {
		return published;
	}
	public void setPublished(boolean published) {
		this.published = published;
	}
	public List<QuestionVo> getQuestionList() {
		return questionList;
	}
	public void setQuestionList(List<QuestionVo> questionList) {
		this.questionList = questionList;
	}
	
}
