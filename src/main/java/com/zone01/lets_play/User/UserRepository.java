package com.zone01.lets_play.User;

import java.util.List;
import org.springframework.data.domain.Pageable;

import org.springframework.data.mongodb.repository.MongoRepository;

public interface UserRepository extends MongoRepository<User, String> {

    User findByUsername(String username);
    User findByEmail(String Email);
    List<User> findByOrderByIdDesc(Pageable pageable);
    List<User> findByIdLessThanOrderByIdDesc(Integer lastId, Pageable pageable);

}