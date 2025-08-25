package com.example.quiz15.service.impl;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.quiz15.constants.QuestionType;
import com.example.quiz15.constants.ResCodeMessage;
import com.example.quiz15.dao.QuestionDao;
import com.example.quiz15.dao.QuizDao;
import com.example.quiz15.entity.Quiz;
import com.example.quiz15.service.ifs.QuizService;
import com.example.quiz15.vo.BasicRes;
import com.example.quiz15.vo.QuizUpdateReq;
import com.example.quiz15.vo.SearchRes;
import com.example.quiz15.vo.QuestionVo;
import com.example.quiz15.vo.QuizCreateReq;
import com.fasterxml.jackson.databind.ObjectMapper;

import jakarta.transaction.Transactional;

@Service
public class QuizServiceImpl implements QuizService {

	// 提供 類別(或Json 格式)與物件之間的轉換
	private ObjectMapper mapper = new ObjectMapper();

	@Autowired
	private QuizDao quizDao;

	@Autowired
	private QuestionDao questionDao;

	// 1.當一個方法中執行多個Dao時(跨表或是同一張表寫多筆資料)這些資料應該要算同一次行為，
	// 所以這些資料要馬全部寫入成功，要馬完全失敗太郎
	// 2.@Transactional有效回朔的異常預設是RunTimeException，若發生的異常不是RunTimeException
	// 或其子類別的異常類型，資料皆不會回朔，因此想要讓只要發生任何一種異常時資料都可以回朔
	// ，可以將@Transactional的有效範圍從RunTimeException提高至Exception
	@Transactional(rollbackOn = Exception.class)

	@Override
	public BasicRes create(QuizCreateReq req) throws Exception {
		// 參數檢查已透過@Valid驗證了
		try {
			// 檢查日期:使用排除法
			BasicRes checkRes = checkDate(req.getStartDate(), req.getEndDate());
			if (checkRes.getCode() != 200) {// 不等於200表示檢查出錯誤
				return checkRes;
			}

			// 1.開始日期不能比結束時間晚 2.開始日期不能比當前創建的日期早
			// 判斷式:假設開始日期比結束日期晚 或 開始日期比當前早 -->錯誤訊息
			// LocalDate.now() --> 取得當前日期
			if (req.getStartDate().isAfter(req.getEndDate()) || //
					req.getStartDate().isBefore(LocalDate.now())) {
				return new BasicRes(ResCodeMessage.DATE_fORMAT_ERROR.getCode(), //
						ResCodeMessage.DATE_fORMAT_ERROR.getMessage());
			}
			
			
			// 新增問卷
			quizDao.insert(req.getName(), req.getDescription(), req.getStartDate(), //
					req.getEndDate(), req.isPublished());

			// 新增
			int quizId = quizDao.getMaxQuizId();
			// 新增問題
			List<QuestionVo> questionVoLost = req.getQuestionList();
			for (QuestionVo vo : questionVoLost) {
				checkRes = checkQuestionType(vo);
				// 呼叫方法 checkQuestionType 得到的 res 若是 null，表示檢查都沒問題，
				// 因為方法中檢查到最後都沒問題時是回傳 成功
				if (checkRes.getCode() != 200) {
					// 因為前面已經執行了QuizDao.insert，所以這邊要拋出Exception
					// 才會讓@Trancantional
					throw new Exception(checkRes.getMessage());
				}
				// 檢查題目類型與選項
				// 因為mySQL沒有List格式所以把options 資料格式從 List<String> 轉成String
				List<String> optionList = vo.getOptions();
				String str = mapper.writeValueAsString(optionList);

				// 要記得設定quizId
				questionDao.insert(quizId, vo.getQuestionId(), vo.getQuestion(), vo.getType(), //
						vo.isRequired(), str);

			}
			return new BasicRes(ResCodeMessage.SUCCESS.getCode(), //
					ResCodeMessage.SUCCESS.getMessage());
		} catch (Exception e) {
			// 不能return BasicRes而是要將發生的異常拋出去，這樣@Transactional才會生效
			throw e;
		}
	}

	
	
	
	private BasicRes checkQuestionType(QuestionVo vo) {

		// 1.檢查type 是否規定的類型
		String type = vo.getType();
		if (!type.equalsIgnoreCase(QuestionType.SINGLE.getType())//
				&& !type.equalsIgnoreCase(QuestionType.MULTI.getType())//
				&& !type.equalsIgnoreCase(QuestionType.TEXT.getType())) {

			return new BasicRes(ResCodeMessage.QUESTION_TYPE_ERROR.getCode(), //
					ResCodeMessage.QUESTION_TYPE_ERROR.getMessage());
		}

		// 2.type 是單選題或多選時，選項(option)至少要有2個
		// 假設type不等於TEXT的時候 就表示type=單或多選
		if (!type.equalsIgnoreCase(QuestionType.TEXT.getType())) {

			// 單選或多選時，選項至少要有兩個
			if (vo.getOptions().size() < 2) {
				return new BasicRes(ResCodeMessage.OPTOINS_SUFFICIENT.getCode(), //
						ResCodeMessage.OPTOINS_SUFFICIENT.getMessage());
			}

		} else { // else-->type 是text -->選項應該是null或size=0
					// 假設 選項不是null或選項的List中有值
			if (vo.getOptions() != null && vo.getOptions().size() > 0) {
				return new BasicRes(ResCodeMessage.TEXT_HAS_OPTIONS_ERROR.getCode(), //
						ResCodeMessage.TEXT_HAS_OPTIONS_ERROR.getMessage());
			}
		}
		return new BasicRes(ResCodeMessage.SUCCESS.getCode(), //
				ResCodeMessage.SUCCESS.getMessage());

	};

	
	
	
	
	private BasicRes checkDate(LocalDate startDate, LocalDate endDate) {
		// 1.開始日期不能比結束時間晚 2.開始日期不能比當前創建的日期早
		// 判斷式:假設開始日期比結束日期晚 或 開始日期比當前早 -->錯誤訊息
		// LocalDate.now() --> 取得當前日期
		if (startDate.isAfter(endDate)//
				|| startDate.isBefore(LocalDate.now())) {
			return new BasicRes(ResCodeMessage.DATE_fORMAT_ERROR.getCode(), //
					ResCodeMessage.DATE_fORMAT_ERROR.getMessage());
		}

		return new BasicRes(ResCodeMessage.SUCCESS.getCode(), //
				ResCodeMessage.SUCCESS.getMessage());
	}

	
	
	
	
	
	   @Override
	    public BasicRes update(QuizUpdateReq req) {
		  // 參數檢查已透過@Valid驗證了

		  // 更新是更新已存在的問卷
		  try {
			  // 1.檢查quizId是否存在
			 int quizId=req.getQuizId();
			 int count = quizDao.getCountByQuizId(req.getQuizId());
			 if (count != 1) {
				return new BasicRes(ResCodeMessage.NOT_FOUND.getCode(), //
						ResCodeMessage.NOT_FOUND.getMessage());
			}
			// 2.檢查日期
				BasicRes checkRes = checkDate(req.getStartDate(), req.getEndDate());
				if (checkRes.getCode() != 200) {// 不等於200表示檢查出錯誤
					return checkRes;
			}
			// 3.更新問卷	
			int updateRes=quizDao.update(quizId, req.getName(), req.getDescription(), //
					req.getStartDate(), req.getEndDate(), req.isPublished());
			if(updateRes!=1) {//表示沒更新成功
				return new BasicRes(ResCodeMessage.QUIZ_UPDATE_FALED.getCode(), //
						ResCodeMessage.QUIZ_UPDATE_FALED.getMessage());
			}
			// 4.刪除同一張問卷的所有問題
			 questionDao.deleteByQuizId(quizId);
			
			// 5.檢查問題
				List<QuestionVo>questionVoList =req.getQuestionList();
			for(QuestionVo vo:questionVoList) {
				checkRes = checkQuestionType(vo);
				// 方法中檢查到最後都沒問題時是回傳 成功
				if (checkRes.getCode() != 200) {
					// 因為前面已經執行了QuizDao.insert，所以這邊要拋出Exception
					// 才會讓@Trancantional生效
				throw new Exception(checkRes.getMessage());
			}
				// 因為mySQL沒有List格式所以把options 資料格式從 List<String> 轉成String
				List<String> optionList = vo.getOptions();
				String str = mapper.writeValueAsString(optionList);

				// 要記得設定quizId
				questionDao.insert(quizId, vo.getQuestionId(), vo.getQuestion(), vo.getType(), //
						vo.isRequired(), str);

		}
				

		} catch (Exception e) {

			
			
			
			
		}

		  return new BasicRes(ResCodeMessage.SUCCESS.getCode(), //
					ResCodeMessage.SUCCESS.getMessage());
	}




	   @Override
	   public SearchRes getAllQuizs()  {
		List<Quiz> list = quizDao.getAll();
		return new SearchRes(ResCodeMessage.SUCCESS.getCode(), //
				ResCodeMessage.SUCCESS.getMessage(),list);
	   }

}
