package com.translate.ml.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.translate.ml.Model.Consumer;

import jakarta.transaction.Transactional;

@Repository
public interface ConsumerRepository extends JpaRepository<Consumer, Long>
{


	@Query("select count(C) from Consumer C where C.email=:email")
	int validateEmail(String email);
	
	
	@Query("select count(C) from Consumer C where C.username=:username")
	int validateUsername(String username);
	
	@Modifying
	@Transactional
	@Query("update Consumer C set C.email_valid=?2 where C.userid=?1")
	int verifyotp(Long useridSession, String verifystatus);


	@Query("SELECT C FROM Consumer C WHERE (C.email = :first OR C.username = :first) AND C.password = :password")
	Consumer loginvalidate(String first, String password);

	
	@Modifying
	@Transactional
	@Query("update Consumer C set C.password=?2 where C.userid = ?1")
	int changepass(Long userid, String newpwd);

	@Modifying
	@Transactional
	@Query("update Consumer C set C.password=?2 where C.email = ?1")
	int updatepassword(String email, String newPassword);

	@Modifying
	@Transactional
	@Query("update Consumer C set C.profileurl=?2  where C.userid=?1")
	int updateImage(String userid, String profileImage);


}

