package com.example.bootjpaexample.repository;

import com.example.bootjpaexample.Entities.User;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface UserRepository extends CrudRepository<User,Integer> {

    //writing custom queries Using @Query , JPQL and native sql queries
    @Query("Select u FROM User u")
    public List<User> getAllUser();

    //get user by name using @Param , this is used for binding the the parameters of the functions
    @Query("SELECT u From User u WHERE u.name = :n")  //parameterized query
    public List<User> getUserByName(@Param("n") String name);

    //native sql query
    @Query(value="SELECT * FROM user" , nativeQuery = true)
    public List<User> getUser();
}
