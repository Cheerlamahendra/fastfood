package com.backbenchersclube.backbenchersclube.Repositories;

import com.backbenchersclube.backbenchersclube.EntityClasess.UserSignUpEntity;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;


@Repository
public interface UserSignUpRepository extends JpaRepository<UserSignUpEntity, Long>
{

    @Query(value="select u.userName FROM UserSignUpEntity u where u.email=:emailId ")
     String findUsernameByEmail(@Param("emailId") String email);


    @Query(value = " select u.userName FROM UserSignUpEntity u where u.email=:emailId AND u.password=:pwd")
    String findByEmailANDPassword(@Param("emailId") String email, @Param("pwd") String pwd);

}
