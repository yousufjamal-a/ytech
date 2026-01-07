package com.ytech.backend.repository;


import com.ytech.backend.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    // Optional (extra marks if you mention this in report)
    User findByEmail(String email);
}
