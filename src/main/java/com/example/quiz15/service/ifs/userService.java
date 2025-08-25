package com.example.quiz15.service.ifs;

import com.example.quiz15.vo.BasicRes;
import com.example.quiz15.vo.addInfoReq;
import com.example.quiz15.vo.loginReq;

public interface userService {
 
	
	
	public BasicRes addInfo(addInfoReq req);
	
	public BasicRes login(loginReq req );

}
