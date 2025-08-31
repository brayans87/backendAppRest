package com.appRest.controRegistro_Backend.repo;


import com.appRest.controRegistro_Backend.model.User;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

public interface IUserRepo extends IGenericRepo<User, Integer>{

    //SELECT * FROM User u WHERE u.username = ?
    //@Query("FROM User u WHERE u.username = :username)
    User findOneByUsername(String username); //DerivedQueries

    @Transactional
    @Modifying
    @Query("UPDATE User us SET us.password = :password WHERE us.username = :username")
    void changePassword(@Param("username") String username, @Param("password") String newPassword);

}
