package com.example.quiz15.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.quiz15.constants.ResCodeMessage;
import com.example.quiz15.dao.UserDao;
import com.example.quiz15.entity.User;
import com.example.quiz15.service.ifs.userService;
import com.example.quiz15.vo.BasicRes;
import com.example.quiz15.vo.addInfoReq;
import com.example.quiz15.vo.loginReq;

@Service
public class userServiceimpl implements userService {
	private BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

	@Autowired
	private UserDao userDao;

	@Override
	public BasicRes addInfo(addInfoReq req) {
		// req的參數檢查已經在類別User中經過Vaildation驗證
		// 1.檢查帳號是否已存在
		// 透過PK(email)去取得count數，只會得到0或1
		int count = userDao.getCountByEmail(req.getEmail());
		if (count == 1) {// email是PK，若count=1 表示帳號存在
			return new BasicRes(ResCodeMessage.EMAIL_EXISTS.getCode(), //
					ResCodeMessage.EMAIL_EXISTS.getMessage());
		}
		// 2.新增資訊

		try {
			userDao.addInfo(req.getName(), req.getPhone(), req.getEmail(), //
					req.getAge(), encoder.encode(req.getPassword()));
			return new BasicRes(ResCodeMessage.SUCCESS.getCode(), //
					ResCodeMessage.SUCCESS.getMessage());
		} catch (Exception e) {
			return new BasicRes(ResCodeMessage.ADD_INFO_ERROR.getCode(), //
					ResCodeMessage.ADD_INFO_ERROR.getMessage());
		}
	}

	@Override
	public BasicRes login(loginReq req) {

		// 3. 先透過 Email 從 DB 取得資料後再比對密碼
		// 3.1 無法直接使用 Email 和 password 從 DB 取得資料，因為相同的 password 值經由
		// BCryptPasswordEncoder 加密後會得到不一樣的值
		User user = userDao.getByEmail(req.getEmail());
		// 透過email取得一筆資料，email1不存在時會得null
		if (user == null) {
			return new BasicRes(ResCodeMessage.NOT_FOUND.getCode(), //
					ResCodeMessage.NOT_FOUND.getMessage());
		}//比對密碼(前面加!的話代表 encoder.matches==false)
		if (!encoder.matches(req.getPassword(), user.getPassword())) {
			return new BasicRes(ResCodeMessage.PASSWORD_MISMATCH.getCode(), //
					ResCodeMessage.PASSWORD_MISMATCH.getMessage());
		}
		return new BasicRes(ResCodeMessage.PASSWORD_MISMATCH.getCode(), //
				ResCodeMessage.PASSWORD_MISMATCH.getMessage());
	}

}
