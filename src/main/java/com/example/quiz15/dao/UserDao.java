package com.example.quiz15.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.example.quiz15.entity.User;

import jakarta.transaction.Transactional;

      @Repository
      public interface UserDao extends JpaRepository<User, String> {
    	//select count(欄位名)from 表 where 條件:用來計算該欄位的值滿足條件的筆數;不存在會得0
	  @Query
	  (value = "select count(email) from user where email = ?1", nativeQuery = true)
	        public int getCountByEmail(String email);
	  
	  @Query
	  (value="select * from user where email =?1",nativeQuery=true)
	  public User getByEmail(String email);
	  
	  
            
	//只要有動到資料庫就要加這兩個@Modifying、@Transactional
	  @Modifying
      @Transactional
	  @Query
	  (value = "insert into user(name, phone, email, age, password) values "//
	  	+ "(?1, ?2, ?3, ?4, ?5)", nativeQuery = true)
        public void addInfo(String name,String phone,String email,int age,String password);
            
            
	
            
   }