package com.example.usermanager.repository;

import com.example.usermanager.model.User;
import org.springframework.data.repository.CrudRepository;

public interface UserRepository extends CrudRepository<User, Long> {

}


